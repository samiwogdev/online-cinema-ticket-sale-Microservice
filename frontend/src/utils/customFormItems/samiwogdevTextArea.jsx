import { Field, useField } from 'formik'
import React from 'react'

export default function samiwogdevTextArea({...props}) {

    const [field, meta] = useField(props)

  return (

    <Field as="textarea" {...field} {...props}>

    </Field>
  )
}
