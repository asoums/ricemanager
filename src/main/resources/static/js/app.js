/**
 * Aboubakar Soumahoro
 */
$(document).ready(function () {

    var table = $('#table').DataTable({
        mark: true,
        dom: 'Bfrtip',
        lengthMenu: [
            [10, 25, 50, 100, -1],
            ['10 lignes', '25 lignes', '50 lignes', '100 lignes', 'Voir Tout']
        ],
        buttons: [
            'pageLength',
            {
                text: 'Exporter en Excel',
                extend: 'excelHtml5',
                exportOptions: {
                    columns: ':visible'
                }
            },
            {
                text: 'Imprimer',
                extend: 'print',
                exportOptions: {
                    columns: ':visible'
                }
            }
        ],
        columDefs: [{
            targets: -1,
            visible: false
        }]
    });

    // 4) Search on Multiple Columns
   /* $('#table tfoot th').each(function () {
        var title = $('#table tfoot th').eq($(this).index()).text();
        $(this).html('<input type="text" placeholder="Search ' + title + '" />');
    });*/

    table.columns().eq(0).each(function (colIdx) {
        $('input', table.column(colIdx).footer()).on('keyup change', function () {
            table
                .column(colIdx)
                .search(this.value)
                .draw();
        });
    });

});





$(document).ready(function () {

    var table = $('#table2').DataTable({
        mark: true,
        dom: 'Bfrtip',
        lengthMenu: [
            [10, 25, 50, 100, -1],
            ['10 lignes', '25 lignes', '50 lignes', '100 lignes', 'Voir Tout']
        ],
        buttons: [
            'pageLength',
            {
                text: 'Exporter en Excel',
                extend: 'excelHtml5',
                exportOptions: {
                    columns: ':visible'
                }
            },
            {
                text: 'Imprimer',
                extend: 'print',
                exportOptions: {
                    columns: ':visible'
                }
            }
        ],
        columDefs: [{
            targets: -1,
            visible: false
        }]
    });

    // 4) Search on Multiple Columns
    /* $('#table2 tfoot th').each(function () {
         var title = $('#table2 tfoot th').eq($(this).index()).text();
         $(this).html('<input type="text" placeholder="Search ' + title + '" />');
     });*/

    table.columns().eq(0).each(function (colIdx) {
        $('input', table.column(colIdx).footer()).on('keyup change', function () {
            table
                .column(colIdx)
                .search(this.value)
                .draw();
        });
    });

});
