describe('Notes App E2E', () => {
  beforeEach(() => {
    cy.visit('http://localhost:5173')
  })

  it('should create and then delete a note', () => {
  const title = 'Cypress Test Title'
  const text = 'This is a test note from Cypress'

  cy.get('button.submit-btn').click()
  cy.contains(title).should('be.visible')

  cy.contains(title).closest('.note-card').find('button').contains('Видалити').click()

  cy.contains(title, { timeout: 10000 }).should('not.exist')
})
})