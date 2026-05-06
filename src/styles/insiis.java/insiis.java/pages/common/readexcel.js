/**
 * EXCEL盘片导入
 * @author 周兆巍
 * <script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
 */

    ////////////////时间格式的控制////////////////////////
    function formatJsDate(date){ 	
        var date=new Date(""+date);
        var time= date.format('Y-m-d'); 
        return time;  	
    }
       
	function readExcel(paraNum)//paraNum代表盘片导入时有多少个属性（即一行有多少字段）
	{
		var filePath="";
		filePath=document.all.upfile.value;
		odin.msg="导盘处理中....";	
		if(filePath!=null&&filePath!=""){
			filePath=filePath.replace("\\","\\\\");
			var i;
			i = 1;
		    var oXL = new ActiveXObject("Excel.Application"); 
		    var oWB = oXL.Workbooks.open(filePath);	
		    var oSheet = oWB.ActiveSheet;
			var colcount=oWB.Worksheets(1).UsedRange.Cells.Rows.Count;
			var colcolumn=oWB.Worksheets(1).UsedRange.Columns.Count;	
			var gridData=new Array();
			var length=parseInt(paraNum);
			while(i<=colcount)
			{	
			   var obj=new Array(length);
			   for(var j=1;j<=length;j++){ 		  	       	
			     	obj[j-1]=oSheet.Cells(i,j).value;
			   } 
			   gridData[i-1]=obj;
			   i=i+1;
			}
			oWB.close();
	        return gridData;
		}
	}
	
	function readExcel2(fPath,paraNum)//paraNum代表盘片导入时有多少个属性（即一行有多少字段）
	{
		var filePath="";
		filePath=fPath;
		odin.msg="导盘处理中....";	
		if(filePath!=null&&filePath!=""){
			filePath=filePath.replace("\\","\\\\");
			var i;
			i = 1;
		    var oXL = new ActiveXObject("Excel.Application"); 	   
		    var oWB = oXL.Workbooks.open(filePath);	   
		    var oSheet = oWB.ActiveSheet;
			var colcount=oWB.Worksheets(1).UsedRange.Cells.Rows.Count;
			var colcolumn=oWB.Worksheets(1).UsedRange.Columns.Count;	
			var gridData=new Array();
			//alert(paraNum);
			var length=parseInt(paraNum);
			while(i<=colcount)
			{	
			   var obj=new Array(length);
			   for(var j=1;j<=length;j++){ 		   	       	
			     	obj[j-1]=oSheet.Cells(i,j).value;
			   } 
			   gridData[i-1]=obj;
			   i=i+1;
			}
			oWB.close();
	        return gridData;
		}
	}


