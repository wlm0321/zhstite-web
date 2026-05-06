

	var arrayStore = new Array(); 
	var eae031 = "";
	var canSave = false;
	var model="0";

	var fileNameSim = "退休基本档案信息查询";
	var sheetNameSim = "退休基本档案信息查询";
	var querySQLSim = "";
	
	function canBenefitPause(response){
		document.all.aac001.value=response.aac001;
	}
	function daoru(){
		document.getElementById("div1").style.display="";
		document.getElementById("div3").style.display="";
	}
	function quxiao(){
		document.getElementById("div1").style.display="none";
		document.getElementById("div3").style.display="none";
	}
	function queding(){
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
			var checkData=new Array();
			var aa=['num','aae135','aac003','aab001','eaz049','aae010','aae009','eac014','eac016','aae007','eae007','eae008','eac015'];
			while(i<=colcount)
			{	
			   
				checkData[i]={};
			   for(var j=1;j<=14;j++){ 	
			   if(oSheet.Cells(i,j).value){	       	
			     	checkData[i][aa[j-1]]=oSheet.Cells(i,j).value;
			     	}else {
			     	checkData[i][aa[j-1]]='';
			     	}
			   } 
			   i=i+1;
			}
			oWB.close();
	   //     alert(Ext.util.JSON.encode(checkData));
		}
		checkshuju(checkData,checkDataSucc,null);
		document.getElementById("div1").style.display="none";
		document.getElementById("div3").style.display="none";
}
	function checkDataSucc(response){
		var df01Store=Ext.getCmp("list").store;
		var df01Data=new Array(response.data.length);		

		for(var i=0;i<response.data.length;i++){
			df01Data[i]=new Ext.data.Record({});			
			for(k in response.data[i]){
				df01Data[i].data[k]=response.data[i][k];
			}
		}
	//	for(var i=0;i<response.data.length;i++){
	//		df01Data[i].data=response.data[i];			
	//	}
		df01Store.removeAll();
  		df01Store.add(df01Data); 
	}
	function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;	
	}
	
	function doQuery(){
		
		var temp_date = Date.addMonthYM(SysParam.pjym,1);
		
		var sql="select decode(ic04fb.eac075,'1','养老转入受理','医疗转入受理') eac075,ac01.aae135,ac01.eac001,ac01.aac003,"+
  				"ic04.aac077,ic04.aac076,ic04.aae004,ic04fb.aae007,ic04.aac079,c.operatorname,a.aae036,decode(a.eae024,'0','未回退','1','已回退') eac024"+
   				" from sbds_userlog a,sbds_syslog b,ic04 ic04,ic04fb ic04fb,ac01 ac01,sysuser c where a.opseno=b.opseno"+
   				" and b.tabname ='IC04FB' and b.prseno=ic04fb.prseno and ic04.aac079=ic04fb.aac079 and ic04.eac075=ic04fb.eac075"+
   				" and a.aae011=c.username and ac01.aac001=ic04fb.aac001 and a.functionid in( '58526615793731C85928AB0773626862','6c8202575cf1738a42fd59dabcbb36ec')"+
   				" and a.opseno not in (select opseno from sbds_userlog where functionid in (select functionid from sysfunction where parent='8ad282646e34700b016e3472c8ae0002')) and ic04fb.eac075='1'";
		
		
		var aac001 = document.all.aac001.value;
		if(aac001){
			sql = sql + " and ac01.aac001="+aac001;
		}	
		
		var begin = document.all.begin.value;
		if(begin){
			sql = sql + " and to_char(a.aae036,'yyyymmdd')>="+begin.replace(/-/g,"");
		}		
		var end = document.all.end.value;
		if(end){
			sql = sql + " and to_char(a.aae036,'yyyymmdd')<="+end.replace(/-/g,"");
		}
		var aab301 = document.all.aab301.value;	
		if(aab301!=null&&aab301!=''&&aab301!='undefined'){
		sql=sql+" and exists (SELECT 1 FROM ac20 e,ae10 g WHERE aae140='10' and e.aaz001=g.aaz001 and g.aab301='"+aab301+"' and ac01.aac001=e.aac001)"
		}
			
		//odin.alert(sql);
    	odin.loadPageGridWithQueryParams('list', {querySQL:sql,sqlType:"SQL"});

    	
	}
	function doQuery_yl(){
		
		var temp_date = Date.addMonthYM(SysParam.pjym,1);
		
		var sql="select decode(ic04fb.eac075,'1','养老转入受理','医疗转入受理') eac075,ac01.aae135,ac01.eac001,ac01.aac003,"+
  				"ic04.aac077,ic04.aac076,ic04.aae004,ic04fb.aae007,ic04.aac079,c.operatorname,a.aae036,decode(a.eae024,'0','未回退','1','已回退') eac024"+
   				" from sbds_userlog a,sbds_syslog b,ic04 ic04,ic04fb ic04fb,ac01 ac01,sysuser c where a.opseno=b.opseno"+
   				" and b.tabname ='IC04FB' and b.prseno=ic04fb.prseno and ic04.aac079=ic04fb.aac079 and ic04.eac075=ic04fb.eac075"+
   				" and a.aae011=c.username and ac01.aac001=ic04fb.aac001 and a.functionid in( '58526615793731C85928AB0773626862','6c8202575cf1738a42fd59dabcbb36ec')"+
   				" and a.opseno not in (select opseno from sbds_userlog where functionid in (select functionid from sysfunction where parent='8ad282646e34700b016e3472c8ae0002')) and ic04fb.eac075<>'1'";
   				
		
		
		var aac001 = document.all.aac001.value;
		if(aac001){
			sql = sql + " and ac01.aac001="+aac001;
		}	
		
		var begin = document.all.begin.value;
		if(begin){
			sql = sql + " and to_char(a.aae036,'yyyymmdd')>="+begin.replace(/-/g,"");
		}		
		var end = document.all.end.value;
		if(end){
			sql = sql + " and to_char(a.aae036,'yyyymmdd')<="+end.replace(/-/g,"");
		}	
		var aab301 = document.all.aab301.value;	
		//odin.alert(sql);
		if(aab301!=null&&aab301!=''&&aab301!='undefined'){
		sql=sql+" and exists (SELECT 1 FROM ac20 e,ae10 g WHERE aae140='20' and e.aaz001=g.aaz001 and g.aab301='"+aab301+"' and ac01.aac001=e.aac001)"
		}	
		//odin.alert(sql);
    	odin.loadPageGridWithQueryParams('list', {querySQL:sql,sqlType:"SQL"});

    	
	}
	
	
	function expPersonInfo(){
		if(!canSave){
			odin.alert("请先查询，再导出数据！");
			return;
		}
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");				
	}
	
	function doQuery1(){
		model="1";
		doQuery();
	}
	function download(){
		var gridItemStore=Ext.getCmp("list").store;
		var check="";
		var saveData=new Array();
		var j=0;
		var rizhi="";
		for(var i=0;i<gridItemStore.data.length;i++){
			if(gridItemStore.data.itemAt(i).get('isselect')==true){
				saveData[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
					saveData[j][k]=gridItemStore.data.itemAt(i).data[k];
					if(k=="aae135"){
					
						rizhi=rizhi+"身份证:"+gridItemStore.data.itemAt(i).data[k]+";";
					}
					if(k=="aac003"){
						rizhi=rizhi+"姓名:"+gridItemStore.data.itemAt(i).data[k]+";";
					}
					
				}
				j++;
			}}
			var store = Ext.util.JSON.encode(saveData);//把数组打包成json
		    document.all.saveDate.value=store;
		    document.all.rizhi.value="null";
			 save();
	}
	function save(){
	odin.submit(RegisterForm,saveSucc,null);
	}
	function saveSucc(){
		alert("保存成功");
		odin.reset();
	}
	function seleAll(){
	var gridItemStore=Ext.getCmp("list").store;
	var count=0;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('isselect')==true)
 			count=count+1;
		}
	if(count==gridItemStore.data.length){
		for(var i=0;i<gridItemStore.data.length;i++){
			odin.ext.getCmp('list').store.data.itemAt(i).set('isselect',false);
			}
		}else {
		for(var i=0;i<gridItemStore.data.length;i++){
			odin.ext.getCmp('list').store.data.itemAt(i).set('isselect',true);
			}
			}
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
		var gridItemStore=Ext.getCmp("list").store;
//		var k=1;
		if(getExplorer()=='ie') {                
                var oXL = new ActiveXObject("Excel.Application"); 
                var oWB = oXL.Workbooks.Add();  
                var oSheet = oWB.Worksheets(1); 
                oSheet.Cells(1,1).Value="序号";
                oSheet.Cells(1,2).Value="转入类型";
                oSheet.Cells(1,3).Value="身份证"; 
                oSheet.Cells(1,4).Value="手册号"; 
                oSheet.Cells(1,5).Value="姓名";
                oSheet.Cells(1,6).Value="转出地社保机构名称";
                oSheet.Cells(1,7).Value="转出地社保机构地址";
                oSheet.Cells(1,8).Value="收件人";
                oSheet.Cells(1,9).Value="转出地社保联系电话";
                oSheet.Cells(1,10).Value="转出地邮政编码";
                oSheet.Cells(1,11).Value="经办人";
                oSheet.Cells(1,12).Value="经办时间";
                oSheet.Cells(1,13).Value="回退";
                var j=1;
                for(var i=0;i<gridItemStore.data.length;i++){    	
		
					oSheet.Cells(j+1,1).Value=j;					
                	oSheet.Cells(j+1,2).Value=gridItemStore.data.itemAt(i).data['eac075'];
                	oSheet.Cells(j+1,3).NumberFormatLocal="@";
                	oSheet.Cells(j+1,3).Value=gridItemStore.data.itemAt(i).data['aae135'];
                	oSheet.Cells(j+1,4).NumberFormatLocal="@";
               	 	oSheet.Cells(j+1,4).Value=gridItemStore.data.itemAt(i).data['eac001'];               	 	
                	oSheet.Cells(j+1,5).Value=gridItemStore.data.itemAt(i).data['aac003'];
                	oSheet.Cells(j+1,6).Value=gridItemStore.data.itemAt(i).data['aac077'];
                	oSheet.Cells(j+1,7).Value=gridItemStore.data.itemAt(i).data['aac076'];
                	oSheet.Cells(j+1,8).Value=gridItemStore.data.itemAt(i).data['aae004'];
                	oSheet.Cells(j+1,12).NumberFormatLocal="@";
                	oSheet.Cells(j+1,9).Value=gridItemStore.data.itemAt(i).data['aae007'];
                	oSheet.Cells(j+1,10).Value=gridItemStore.data.itemAt(i).data['aac079'];
                	oSheet.Cells(j+1,11).Value=gridItemStore.data.itemAt(i).data['operatorname'];
                	oSheet.Cells(j+1,12).NumberFormatLocal="@";
                	oSheet.Cells(j+1,12).Value=gridItemStore.data.itemAt(i).data['aae036'];
                	oSheet.Cells(j+1,13).Value=gridItemStore.data.itemAt(i).data['eac024'];
                	j++;

                }
                oXL.Visible = true; 
                oXL.UserControl   =   true;    
                var fname = oXL.Application.GetSaveAsFilename("养老医疗日志下载.xls", "Excel Spreadsheets (*.xls), *.xls");  
            	oWB.SaveAs(fname);  
            	oWB.Close();  
            	oXL.Quit();  
            	idTmr = window.setInterval("Cleanup();", 1);
			}else{
 //               tableToExcel('ta')
  		      var table="<table><tr><td>序号</td><td>身份证</td><td>姓名</td><td>单位编号</td><td>银行名称</td><td>银行卡号</td><td>银行账户名</td><td>收款人姓名</td><td>错误信息</td></tr>"; 
    		  var j=1;
    		  for(var i=0;i<gridItemStore.data.length;i++){
    		  	if(gridItemStore.data.itemAt(i).get('isselect')==false){
    		   		table+="<tr><td>"+j+"</td>";
    		   		table+="<td>"+j+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aae135']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aac003']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aab001']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['eaz049']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aae010']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aae009']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['eac014']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['err']+"</td></tr>";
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
		var gridItemStore=Ext.getCmp("list").store;
//		var k=1;
		if(getExplorer()=='ie') {                
                var oXL = new ActiveXObject("Excel.Application"); 
                var oWB = oXL.Workbooks.Add();  
                var oSheet = oWB.Worksheets(1); 
                oSheet.Cells(1,1).Value="序号";
                oSheet.Cells(1,2).Value="身份证"; 
                oSheet.Cells(1,3).Value="姓名"; 
                oSheet.Cells(1,4).Value="单位编号";
                oSheet.Cells(1,5).Value="银行名称";
                oSheet.Cells(1,6).Value="银行卡号";
                oSheet.Cells(1,7).Value="银行账户名";
                oSheet.Cells(1,8).Value="收款人姓名";
                oSheet.Cells(1,9).Value="错误信息";
                var j=1;
                for(var i=0;i<gridItemStore.data.length;i++){    	
                	if(gridItemStore.data.itemAt(i).get('isselect')==true){
 //               	oSheet.Columns(k).NumberFormatLocal="@";
//                	k++; 				
					
					
					oSheet.Cells(j+1,2).NumberFormatLocal="@";
                	oSheet.Cells(j+1,2).Value=gridItemStore.data.itemAt(i).data['aae135']; 
                	oSheet.Cells(j+1,3).Value=gridItemStore.data.itemAt(i).data['aac003'];
                	oSheet.Cells(j+1,4).NumberFormatLocal="@";
               	 	oSheet.Cells(j+1,4).Value=gridItemStore.data.itemAt(i).data['aab001'];
                	oSheet.Cells(j+1,5).Value=gridItemStore.data.itemAt(i).data['eaz049'];
                	oSheet.Cells(j+1,6).NumberFormatLocal="@";
                	oSheet.Cells(j+1,6).Value=gridItemStore.data.itemAt(i).data['aae010'];
                	oSheet.Cells(j+1,7).Value=gridItemStore.data.itemAt(i).data['aae009'];
                	oSheet.Cells(j+1,8).Value=gridItemStore.data.itemAt(i).data['eac014'];
                	oSheet.Cells(j+1,9).Value=gridItemStore.data.itemAt(i).data['err'];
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
  		      var table="<table><tr><td>序号</td><td>身份证</td><td>姓名</td><td>单位编号</td><td>银行名称</td><td>银行卡号</td><td>银行账户名</td><td>收款人姓名</td><td>错误信息</td></tr>"; 
    		  var j=1;
    		  for(var i=0;i<gridItemStore.data.length;i++){
    		  	if(gridItemStore.data.itemAt(i).get('isselect')==true){
    		   		table+="<tr><td>"+j+"</td>";
    		   		table+="<td>"+j+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aae135']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aac003']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aab001']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['eaz049']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aae010']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aae009']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['eac014']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['err']+"</td></tr>";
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
/*    var tableToExcel = (function() {
    		  var table="<table><tr><td>序号</td><td>身份证</td><td>姓名</td><td>单位编号</td><td>银行名称</td><td>银行卡号</td><td>银行账户名</td><td>收款人姓名</td><td>错误信息</td></tr>"; 
    		  var j=1;
    		  for(var i=0;i<gridItemStore.data.length;i++){
    		  	if(gridItemStore.data.itemAt(i).get('isselect')==false){
    		   		table+="<tr><td>"+j+"</td>";
    		   		table+="<td>"+j+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aae135']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aac003']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aab001']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['eaz049']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aae010']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aae009']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['eac014']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['err']+"</td></tr>";
    		   		}
    		  }	
    		  table+="</table>"
              var uri = 'data:application/vnd.ms-excel;base64,',
              template = '<html xmlns:o="urn:schemas-microsoft-com:office:office" xmlns:x="urn:schemas-microsoft-com:office:excel" xmlns="http://www.w3.org/TR/REC-html40"><head><!--[if gte mso 9]><xml><x:ExcelWorkbook><x:ExcelWorksheets><x:ExcelWorksheet><x:Name>{worksheet}</x:Name><x:WorksheetOptions><x:DisplayGridlines/></x:WorksheetOptions></x:ExcelWorksheet></x:ExcelWorksheets></x:ExcelWorkbook></xml><![endif]--></head><body>'+table+'</body></html>',
                
                base64 = function(s) { return window.btoa(unescape(encodeURIComponent(s))) },
                format = function(s, c) {
                    return s.replace(/{(\w+)}/g,
                    function(m, p) { return c[p]; }) }
                return function(table, name) {
                if (!table.nodeType) table = Ext.getCmp("list").store;
                var ctx = {worksheet: name || 'Worksheet', table: table.innerHTML}
                window.location.href = uri + base64(format(template, ctx))
              }
            })();
            */

