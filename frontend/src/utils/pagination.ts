export const ITEMS_PER_PAGE = 5;

export interface PaginationResult<T> {
    items: T[];
    totalPages: number;
    currentPage: number;
}

export function paginate<T>(
    items: T[],
    currentPage: number,
    itemsPerPage: number = ITEMS_PER_PAGE
): PaginationResult<T> {
    const startIndex = (currentPage - 1) * itemsPerPage;
    const endIndex = startIndex + itemsPerPage;
    const paginatedItems = items.slice(startIndex, endIndex);
    const totalPages = Math.ceil(items.length / itemsPerPage);

    return {
        items: paginatedItems,
        totalPages,
        currentPage,
    };
} 