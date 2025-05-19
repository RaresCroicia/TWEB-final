import React, { useState } from 'react';
import { Box, Button, Checkbox, FormControl, FormControlLabel, FormLabel, Paper, Radio, RadioGroup, TextField, Typography } from '@mui/material';
import { feedbackAPI } from '../api/api';
import Swal from 'sweetalert2';

const Feedback = () => {
    const [formData, setFormData] = useState({
        problemType: '',
        category: '',
        seenMyself: false,
        heardFromFriend: false,
        message: ''
    });

    const handleChange = (e: React.ChangeEvent<HTMLInputElement>) => {
        const { name, value, checked, type } = e.target;
        setFormData(prev => ({
            ...prev,
            [name]: type === 'checkbox' ? checked : value
        }));
    };

    const handleSubmit = async (e: React.FormEvent) => {
        e.preventDefault();

        // Construct the feedback message
        const feedbackMessage = `
Feedback Details:
----------------
Problem Type: ${formData.problemType}
Category: ${formData.category}
Source: ${formData.seenMyself ? 'Seen myself' : ''} ${formData.heardFromFriend ? 'Heard from friend' : ''}

Message:
${formData.message}
        `.trim();

        try {
            await feedbackAPI.submitFeedback(feedbackMessage);
            Swal.fire({
                icon: 'success',
                title: 'Feedback Submitted',
                text: 'Thank you for your feedback!'
            });
            // Reset form
            setFormData({
                problemType: '',
                category: '',
                seenMyself: false,
                heardFromFriend: false,
                message: ''
            });
        } catch (error) {
            Swal.fire({
                icon: 'error',
                title: 'Error',
                text: 'Failed to submit feedback. Please try again.'
            });
        }
    };

    return (
        <Box sx={{ maxWidth: 600, mx: 'auto', mt: 4, p: 2 }}>
            <Paper elevation={3} sx={{ p: 3 }}>
                <Typography variant="h5" gutterBottom>
                    Submit Feedback
                </Typography>
                <form onSubmit={handleSubmit}>
                    <FormControl component="fieldset" fullWidth sx={{ mb: 2 }}>
                        <FormLabel>Problem Type</FormLabel>
                        <RadioGroup
                            name="problemType"
                            value={formData.problemType}
                            onChange={handleChange}
                        >
                            <FormControlLabel 
                                value="website" 
                                control={<Radio />} 
                                label="Problem for website infrastructure" 
                            />
                            <FormControlLabel 
                                value="difficulty" 
                                control={<Radio />} 
                                label="Problem for the difficulty of the course/user" 
                            />
                        </RadioGroup>
                    </FormControl>

                    <FormControl component="fieldset" fullWidth sx={{ mb: 2 }}>
                        <FormLabel>Category</FormLabel>
                        <RadioGroup
                            name="category"
                            value={formData.category}
                            onChange={handleChange}
                        >
                            <FormControlLabel value="courses" control={<Radio />} label="Courses" />
                            <FormControlLabel value="users" control={<Radio />} label="Users" />
                        </RadioGroup>
                    </FormControl>

                    <FormControl component="fieldset" fullWidth sx={{ mb: 2 }}>
                        <FormLabel>Source</FormLabel>
                        <FormControlLabel
                            control={
                                <Checkbox
                                    name="seenMyself"
                                    checked={formData.seenMyself}
                                    onChange={handleChange}
                                />
                            }
                            label="Seen this myself"
                        />
                        <FormControlLabel
                            control={
                                <Checkbox
                                    name="heardFromFriend"
                                    checked={formData.heardFromFriend}
                                    onChange={handleChange}
                                />
                            }
                            label="Heard from a friend"
                        />
                    </FormControl>

                    <TextField
                        fullWidth
                        multiline
                        rows={4}
                        name="message"
                        label="Your Message"
                        value={formData.message}
                        onChange={handleChange}
                        sx={{ mb: 2 }}
                    />

                    <Button
                        type="submit"
                        variant="contained"
                        color="primary"
                        fullWidth
                        disabled={!formData.problemType || !formData.category || !formData.message}
                    >
                        Submit Feedback
                    </Button>
                </form>
            </Paper>
        </Box>
    );
};

export { Feedback }; 