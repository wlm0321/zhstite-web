	//////////////////桌面清屏/////////////////
	function clear(){
   		odin.reset();	
	} 
	
     //////////////////////盘片导入//////////////////////////////
     function excuteExcel(){
//     	var aae035 = document.all.aae035.value;	
//     	     	if(aae035=='' || aae035==null ){
//     			alert("请先填写日期！");
//     			odin.reset();
//     	}
		var gridData=readExcel("4");
 		var ab01Store=Ext.getCmp("ab01").store;
  		var ab01Data=new Array();
        if(gridData!=null){
	  		for(var i=0;i<gridData.length;i++){
	  			ab01Data[i]=new Ext.data.Record({}); 
	            ab01Data[i].data.check=true;
	            ab01Data[i].data.num=gridData[i][0];//序号
	           	ab01Data[i].data.aab030=gridData[i][1];//税号
	           	ab01Data[i].data.aab004=gridData[i][2];//单位名称
	           	if(gridData[i][3]==""||gridData[i][3]==null){
	           		ab01Data[i].data.aae035="";
	           	}
	           	else{
	           		ab01Data[i].data.aae035=gridData[i][3];//暂停日期
	           	}
	  		}  		
	  		ab01Store.removeAll();
	  		ab01Store.add(ab01Data); 
        }
        var ab01Json = odin.getGridJsonData("ab01"); 
        checkUnitInsure(ab01Json,checkUnitInsureSuccess,null);  
	 }
	 /////////////////////校验批量导入的人员信息回调成功///////////////////////////////
	 function checkUnitInsureSuccess(response){
	 	var ab01Store=Ext.getCmp("ab01").store;
  		var ab01Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ab01Data[i] = new Ext.data.Record(response.data[i]);
  			ab01Data[i].data.check=response.data[i].check;
 			ab01Data[i].data.num=ab01Store.data.itemAt(i).get('num');//序号
  			ab01Data[i].data.aab001=response.data[i].aab001;
  			ab01Data[i].data.aaz001=response.data[i].aaz001;
  			ab01Data[i].data.aab004=response.data[i].aab004;
  			ab01Data[i].data.aab030=response.data[i].aab030;
  			ab01Data[i].data.aae035=response.data[i].aae035;
  			ab01Data[i].data.aae140="";
  			ab01Data[i].data.aae160="地税非正常户数据";
  			ab01Data[i].data.error=response.data[i].error;
  		}  		
  		ab01Store.removeAll();
  		ab01Store.add(ab01Data); 	 	
	 }
	 
	 
	 ////////////////////////回调失败////////////////////
	 function failfun(response){
//	 	alert("6543456");
	 	odin.showErrorMessage(response);
	 	//odin.reset();
	 }
	 
	function save(){
		odin.getGridJsonData("ab01");
     	odin.submit(document.UnitInsureForm,saveSuccess,failfun);
	}
     
     ////////////////////保存成功后回调成功////////////////////////////
	function saveSuccess(response){
		alert('保存成功');
		clear();		
	}
   
	function query(){}
	function compute(){}
function addaac013(response){
	var aac013=document.all.aac013.value;
	var i;
	var addDate=Ext.getCmp('ab02').store;
	for(i=0;i<addDate.data.length; i++){
		addDate.data.itemAt(i).set("aac013",aac013);
		if(aac013=="2"){
			if(addDate.data.itemAt(i).get("aae140")=="50"&&addDate.data.itemAt(i).get("check")==true){
				if(addDate.data.itemAt(i).get("aaz289")=="5002"){
					addDate.data.itemAt(i).set("check",false);
				}
			}else if(addDate.data.itemAt(i).get("aae140")=="50"&&addDate.data.itemAt(i).get("check")==false){
				if(addDate.data.itemAt(i).get("aaz289")=="5001"){
					addDate.data.itemAt(i).set("check",true);
				}
			}
		}else if(aac013=="3"){
			if(addDate.data.itemAt(i).get("aae140")=="50"&&addDate.data.itemAt(i).get("check")==true){
				if(addDate.data.itemAt(i).get("aaz289")=="5001"){
					addDate.data.itemAt(i).set("check",false);
				}
			}else if(addDate.data.itemAt(i).get("aae140")=="50"&&addDate.data.itemAt(i).get("check")==false){
				if(addDate.data.itemAt(i).get("aaz289")=="5002"){
					addDate.data.itemAt(i).set("check",true);
				}
			}
		}
	}
}
	  //退休失败导出
     function expExcelData2(){
		expExcel("ac01");	
     }
 var idTmr;  
        function  getExplorer() {  
            var explorer = window.navigator.userAgent ;  
            //ie  
            if (explorer.indexOf("MSIE") >= 0) {  
                return 'ie';  
            }  
            //firefox  
            else if (explorer.indexOf("Firefox") >= 0) {  
                return 'Firefox';  
            }  
            //Chrome  
            else if(explorer.indexOf("Chrome") >= 0){  
                return 'Chrome';  
            }  
            //Opera  
            else if(explorer.indexOf("Opera") >= 0){  
                return 'Opera';  
            }  
            //Safari  
            else if(explorer.indexOf("Safari") >= 0){  
                return 'Safari';  
            }  
        }  
        var idTmr;
	function exceldaochu(){
		var gridItemStore=Ext.getCmp("ab01").store;
//		var k=1;
		if(getExplorer()=='ie') {                
                var oXL = new ActiveXObject("Excel.Application"); 
                var oWB = oXL.Workbooks.Add();  
                var oSheet = oWB.Worksheets(1); 
                oSheet.Cells(1,1).Value="序号";
                oSheet.Cells(1,2).Value="单位编码"; 
                oSheet.Cells(1,3).Value="单位名称"; 
                oSheet.Cells(1,4).Value="税号";
                oSheet.Cells(1,5).Value="医疗险种";
                oSheet.Cells(1,6).Value="暂停日期";
                oSheet.Cells(1,7).Value="暂停原因";
                oSheet.Cells(1,8).Value="错误信息";
                var j=1;
                for(var i=0;i<gridItemStore.data.length;i++){    	
                	if(gridItemStore.data.itemAt(i).get('check')==false){					
					oSheet.Cells(j+1,2).NumberFormatLocal="@";
                	oSheet.Cells(j+1,2).Value=gridItemStore.data.itemAt(i).data['aab001']; 
                	oSheet.Cells(j+1,3).Value=gridItemStore.data.itemAt(i).data['aab004'];
                	oSheet.Cells(j+1,4).NumberFormatLocal="@";
               	 	oSheet.Cells(j+1,4).Value=gridItemStore.data.itemAt(i).data['aab030'];
                	oSheet.Cells(j+1,5).Value=gridItemStore.data.itemAt(i).data['aae140'];
                	oSheet.Cells(j+1,6).NumberFormatLocal="@";
                	oSheet.Cells(j+1,6).Value=gridItemStore.data.itemAt(i).data['aae035'];
                	oSheet.Cells(j+1,7).Value=gridItemStore.data.itemAt(i).data['aae160'];
                	oSheet.Cells(j+1,8).Value=gridItemStore.data.itemAt(i).data['error'];
                	oSheet.Cells(j+1,1).Value=j;
                	j++;
                	} 
                }
                oXL.Visible = true; 
                oXL.UserControl   =   true;    
                var fname = oXL.Application.GetSaveAsFilename("未选择人员excel.xls", "Excel Spreadsheets (*.xls), *.xls");  
            	oWB.SaveAs(fname);  
            	oWB.Close();  
            	oXL.Quit();  
            	idTmr = window.setInterval("Cleanup();", 1);
			}else{
  		      var table="<table><tr><td>序号</td><td>单位编码</td><td>单位名称</td><td>税号</td><td>医疗险种</td><td>暂停日期</td><td>暂停原因</td><td>错误信息</td></tr>"; 
    		  var j=1;
    		  for(var i=0;i<gridItemStore.data.length;i++){
    		  	if(gridItemStore.data.itemAt(i).get('check')==false){
    		   		table+="<tr><td>"+j+"</td>";
    		   		table+="<td>"+j+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aab001']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aab004']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aab030']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aae140']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aae035']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aae160']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['error']+"</td></tr>";
    		   		}
    		  }	
    		  table+="</table>";
//    		  var uri = 'data:application/vnd.ms-excel;base64,',
    		  template = '<html xmlns:o="urn:schemas-microsoft-com:office:office" xmlns:x="urn:schemas-microsoft-com:office:excel" xmlns="http://www.w3.org/TR/REC-html40"><head><!--[if gte mso 9]><xml><x:ExcelWorkbook><x:ExcelWorksheets><x:ExcelWorksheet><x:Name>{worksheet}</x:Name><x:WorksheetOptions><x:DisplayGridlines/></x:WorksheetOptions></x:ExcelWorksheet></x:ExcelWorksheets></x:ExcelWorkbook></xml><![endif]--></head><body>'+table+'</body></html>';
    		  var uri = 'data:application/vnd.ms-excel;charset=utf-8,' + encodeURIComponent(template);
			alert(uri);
			  var link = document.createElement("a");
              link.href = uri;

             link.style = "visibility:hidden";
             link.download = FileName + ".xls";

             document.body.appendChild(link);
             link.click();
             document.body.removeChild(link);
            }			
	}
	function Cleanup() {
            window.clearInterval(idTmr);
            CollectGarbage();
        }
 function exceldaochu2(){
		var gridItemStore=Ext.getCmp("ab01").store;
//		var k=1;
		if(getExplorer()=='ie') {                
                var oXL = new ActiveXObject("Excel.Application"); 
                var oWB = oXL.Workbooks.Add();  
                var oSheet = oWB.Worksheets(1); 
                oSheet.Cells(1,1).Value="序号";
                oSheet.Cells(1,2).Value="单位编码"; 
                oSheet.Cells(1,3).Value="单位名称"; 
                oSheet.Cells(1,4).Value="税号";
                oSheet.Cells(1,5).Value="医疗险种";
                oSheet.Cells(1,6).Value="暂停日期";
                oSheet.Cells(1,7).Value="暂停原因";
                oSheet.Cells(1,8).Value="错误信息";
                var j=1;
                for(var i=0;i<gridItemStore.data.length;i++){    	
                	if(gridItemStore.data.itemAt(i).get('check')==true){
 //               	oSheet.Columns(k).NumberFormatLocal="@";
//                	k++; 				
					
					
					oSheet.Cells(j+1,2).NumberFormatLocal="@";
                	oSheet.Cells(j+1,2).Value=gridItemStore.data.itemAt(i).data['aab001']; 
                	oSheet.Cells(j+1,3).Value=gridItemStore.data.itemAt(i).data['aab004'];
                	oSheet.Cells(j+1,4).NumberFormatLocal="@";
               	 	oSheet.Cells(j+1,4).Value=gridItemStore.data.itemAt(i).data['aab030'];
                	oSheet.Cells(j+1,5).Value=gridItemStore.data.itemAt(i).data['aae140'];
                	oSheet.Cells(j+1,6).NumberFormatLocal="@";
                	oSheet.Cells(j+1,6).Value=gridItemStore.data.itemAt(i).data['aae035'];
                	oSheet.Cells(j+1,7).Value=gridItemStore.data.itemAt(i).data['aae160'];
                	oSheet.Cells(j+1,8).Value=gridItemStore.data.itemAt(i).data['error'];
                	oSheet.Cells(j+1,1).Value=j;
                	j++;
                	} 
                }
                oXL.Visible = true; 
                oXL.UserControl   =   true;    
                var fname = oXL.Application.GetSaveAsFilename("已选择人员excel.xls", "Excel Spreadsheets (*.xls), *.xls");  
            	oWB.SaveAs(fname);  
            	oWB.Close();  
            	oXL.Quit();  
            	idTmr = window.setInterval("Cleanup();", 1);
			}else{
 //               tableToExcel('ta')
  		      var table="<table><tr><td>序号</td><td>单位编码</td><td>单位名称</td><td>税号</td><td>医疗险种</td><td>暂停日期</td><td>暂停原因</td><td>错误信息</td></tr>"; 
    		  var j=1;
    		  for(var i=0;i<gridItemStore.data.length;i++){
    		  	if(gridItemStore.data.itemAt(i).get('check')==true){
    		   		table+="<tr><td>"+j+"</td>";
    		   		table+="<td>"+j+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aab001']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aab004']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aab030']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aae140']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aae035']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aae160']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['error']+"</td></tr>";
    		   		}
    		  }	
    		  table+="</table>";
//    		  var uri = 'data:application/vnd.ms-excel;base64,',
    		  template = '<html xmlns:o="urn:schemas-microsoft-com:office:office" xmlns:x="urn:schemas-microsoft-com:office:excel" xmlns="http://www.w3.org/TR/REC-html40"><head><!--[if gte mso 9]><xml><x:ExcelWorkbook><x:ExcelWorksheets><x:ExcelWorksheet><x:Name>{worksheet}</x:Name><x:WorksheetOptions><x:DisplayGridlines/></x:WorksheetOptions></x:ExcelWorksheet></x:ExcelWorksheets></x:ExcelWorkbook></xml><![endif]--></head><body>'+table+'</body></html>';
    		  var uri = 'data:application/vnd.ms-excel;charset=utf-8,' + encodeURIComponent(template);
			alert(uri);
			  var link = document.createElement("a");
              link.href = uri;

             link.style = "visibility:hidden";
             link.download = FileName + ".xls";

             document.body.appendChild(link);
             link.click();
             document.body.removeChild(link);
            }			
	}           
     

