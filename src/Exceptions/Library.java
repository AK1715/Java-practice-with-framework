package Exceptions;

class Library {
    int AvailableBook = 3;

    public void BorrowBook(int BookRequestCount, String member) throws Exception {
        if (BookRequestCount > AvailableBook) {
            throw new BookUnavailableException("Not enough book available");
        } else if (BookRequestCount <= 0) {
            throw new Exception("You must have at least one Book");
        } else if (member == null || member.isEmpty()) {
            throw new memberAvailable("Member Not Found");
        }

    }
}
