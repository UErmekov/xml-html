<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
    <xsl:output method="xml" encoding="UTF-8" indent="yes"/>

    <xsl:template match="/">
        <html>
            <head>
                <meta charset="UTF-8"/>
                <script src="https://cdn.tailwindcss.com"/>
                <title>Футболисты</title>
            </head>
            <body class="min-h-screen bg-gray-50 text-gray-900 p-6">
                <h1 class="text-2xl font-semibold mb-4">Лучшие футболисты</h1>

                <div class="overflow-x-auto rounded-2xl shadow">
                    <table class="min-w-full table-auto bg-white">
                        <thead class="bg-gray-100">
                            <tr class="text-left text-sm font-medium text-gray-600">
                                <th class="px-4 py-3 w-12">#</th>
                                <th class="px-4 py-3">ФИО</th>
                                <th class="px-4 py-3">Возраст</th>
                                <th class="px-4 py-3 w-24">Клуб</th>
                            </tr>
                        </thead>
                        <tbody class="text-sm">
                            <xsl:for-each select="/football/footballer">
                                <tr class="odd:bg-white even:bg-gray-50">
                                    <td class="px-4 py-3">
                                        <xsl:value-of select="position()"/>
                                    </td>
                                    <td class="px-4 py-3">
                                        <a class="text-blue-600 hover:underline" href="details.html?id={@id}">
                                            <xsl:value-of select="name"/>
                                        </a>
                                    </td>
                                    <td class="px-4 py-3">
                                        <xsl:value-of select="age"/>
                                    </td>
                                    <td class="px-4 py-3">
                                        <xsl:value-of select="club"/>
                                    </td>
                                </tr>
                            </xsl:for-each>
                        </tbody>
                    </table>
                </div>
                <p class="mt-3 text-xs text-gray-500">Сгенерировано XSLT</p>
            </body>
        </html>
    </xsl:template>
</xsl:stylesheet>
