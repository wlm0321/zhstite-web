	function getInfo(){
	var aae022;
	var aae024;
	var aae058;
	var	sql="with aa as (select  a.aac001,a.aaz289,a.aae003,a.aae079,a.aae020,a.aae022,a.aae024,a.aae023,a.aae028,a.aae058,b.aab001,c.aaa103 eac131,d.aaa103 eac130,a.eac002"
		sql+=" from ac43 a,ab01 b,(select * from aa10 where aaa100='EAC131')  c, (select * from aa10 where aaa100='EAC130') d,acn2 e where a.aaz001=b.aaz001(+) and b.aab001=c.aaa102(+)  and c.aaa105=d.aaa102(+)";
		sql+=" and a.aae078='1' and a.aae017='0' and a.aae140='25' and a.aac001=e.aac001";
	if(document.all.kssj.value){
		sql+=" and to_char(aae079,'yyyymmdd')>="+document.all.kssj.value;
	}
	if(document.all.jssj.value){
		sql+=" and to_char(aae079,'yyyymmdd')<="+document.all.jssj.value;
	}
	/*if(document.all.aaz289.value){
		sql+=" and a.aaz289='"+document.all.aaz289.value+"'";
	}
	if(document.all.eac133.value){
		sql+=" and e.eac133='"+document.all.eac133.value+"'";
	}
	if(document.all.eac134.value){
		sql+=" and e.eac134='"+document.all.eac134.value+"'";
	}
	if(document.all.eac166.value){
		sql+=" and e.eac166='"+document.all.eac166.value+"'";
	}
	if(document.all.eac401.value){
		sql+=" and e.eac401='"+document.all.eac401.value+"'";
	}
	if(document.all.aae078.value){
		sql+=" and a.aae078='"+document.all.aae078.value+"'";
	}*/
	if(document.all.nd.value){
		sql+=" and aae003 >="+document.all.nd.value+"01 and aae003<="+document.all.nd.value+"12";
		if(document.all.nd.value=='2021'){
			aae022="sum(decode(aae022,610,1,580,1,0)) zcjfrs";
			aae024="sum(decode(aae022,1710,1,0)) qejfrs";
			aae058="sum(decode(aae022,610,1,580,1,1710,1,0)) jfzrs";
		}
		if(document.all.nd.value=='2020'){
			aae022="sum(decode(aae022,560,1,530,1,0)) zcjfrs";
			aae024="sum(decode(aae022,1630,1,0)) qejfrs";
			aae058="sum(decode(aae022,560,1,530,1,1630,1,0)) jfzrs";
		}
		if(document.all.nd.value=='2019'){
			aae022="sum(decode(aae022,490,1,460,1,0)) zcjfrs";
			aae024="sum(decode(aae022,1500,1,1470,1,1380,1,0)) qejfrs";
			aae058="sum(decode(aae022,1500,1,1470,1,1380,1,490,1,460,1,0)) jfzrs";
		}
		if(document.all.nd.value=='2018'){
			aae022="sum(decode(aae022,430,1,400,1,0)) zcjfrs";
			aae024="sum(decode(aae022,1420,1,1390,1,0)) qejfrs";
			aae058="sum(decode(aae022,1420,1,1390,1,430,1,400,1,0)) jfzrs";
		}
		if(document.all.nd.value=='2017'){
			aae022="sum(decode(aae022,380,1,0))  zcjfrs";
			aae024="sum(decode(aae022,1200,1,0)) qejfrs";
			aae058="sum(decode(aae022,1200,1,380,1,0)) jfzrs";
		}
		if(document.all.nd.value=='2016'){
			aae022="sum(decode(aae022,320,1,0)) zcjfrs";
			aae024="sum(decode(aae022,1000,1,0)) qejfrs";
			aae058="sum(decode(aae022,1000,1,320,1,0)) jfzrs";
		}
		if(document.all.nd.value=='2015'){
			aae022="sum(decode(aae022,290,1,0)) zcjfrs";
			aae024="sum(decode(aae022,820,1,0)) qejfrs";
			aae058="sum(decode(aae022,820,1,290,1,0)) jfzrs";
		}
		if(document.all.nd.value=='2014'){
			aae022="sum(decode(aae022,260,1,0)) zcjfrs";			
			aae024="sum(decode(aae022,650,1,0)) qejfrs";
			aae058="sum(decode(aae022,650,1,260,1,0)) jfzrs";
		}
	}else{
		alert("请输入缴费年度");
		return;
	}
		sql+=" ) ";
		var sql2="select '镇街道' eac130,'单位编码' aab001,'单位名称' aab004,count(aac001) zfzrs,sum(decode(aaz289,'2501',1,0)) zcrs,sum(decode(aaz289,'2502',1,0))dxsrs,";
		sql2+="sum(decode(aaz289,'2503',1,0)) xjmrs,sum(decode(aaz289,'2504',1,0)) mzrs,sum(decode(aaz289,'2505',1,0)) flyrs,";
		sql2+=aae022+","+aae024+","+aae058+", sum(decode(aae022,0,1,0)) mjfry,sum(decode(eac002,1,1,0)) tfrs,sum(aae022) grjfze,sum(aae024) zfbzze,sum(decode(eac002,1,aae022,0))tfje,sum(aae022+aae024) hjje from aa ";
		sql2+="union all select * from(select * from ( ";
		sql2+=" select eac130,aab001,eac131 aab004,count(distinct aac001) zfzrs,sum(decode(aaz289,'2501',1,0)) zcrs,sum(decode(aaz289,'2502',1,0))dxsrs,";
		sql2+="sum(decode(aaz289,'2503',1,0)) xjmrs,sum(decode(aaz289,'2504',1,0)) mzrs,sum(decode(aaz289,'2505',1,0)) flyrs,";
		sql2+=aae022+","+aae024+","+aae058+", sum(decode(aae022,0,1,0)) mjfry,sum(decode(eac002,1,1,0)) tfrs,sum(aae022) grjfze,sum(aae024) zfbzze,sum(decode(eac002,1,aae022,0))tfje,sum(aae022+aae024) hjje from aa";
		sql2+=" group by eac130,aab001,eac131";
		 
	    var sql3=" union all select eac130|| '统计' eac130,'' aab001,'' aab004,count(distinct aac001) zfzrs,sum(decode(aaz289, '2501', 1, 0)) zcrs,";
		sql3+="sum(decode(aaz289, '2502', 1, 0)) dxsrs,sum(decode(aaz289, '2503', 1, 0)) xjmrs,sum(decode(aaz289, '2504', 1, 0)) mzrs,";
		sql3+="sum(decode(aaz289, '2505', 1, 0)) flyrs,"+aae022+","+aae024+",";
		sql3+=aae058+",sum(decode(aae022, 0, 1, 0)) mjfry,sum(decode(eac002, 1, 1, 0)) tfrs,";
		sql3+="sum(aae022) grjfze,sum(aae024) zfbzze,sum(decode(eac002, 1, aae022, 0)) tfje,sum(aae022 + aae024) hjje from aa group by eac130)dddd order by dddd.eac130)";
		sql=sql+sql2+sql3;
//		document.all.aaaa.value=sql;
	//odin.alert(sql);
		odin.loadPageGridWithQueryParams("grid",{querySQL:sql,sqlType:"SQL"});	
	}
	function save(){
	}
	function query(){
	}
	function clear(){
	}
	function compute(){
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
		var gridItemStore=Ext.getCmp("grid").store;
//		var k=1;
		if(getExplorer()=='ie') {                
                var oXL = new ActiveXObject("Excel.Application"); 
                var oWB = oXL.Workbooks.Add();  
                var oSheet = oWB.Worksheets(1); 
                oSheet.Cells(1,1).Value="镇街道";
                oSheet.Cells(1,2).Value="单位编码"; 
                oSheet.Cells(1,3).Value="单位名称"; 
                oSheet.Cells(1,4).Value="总人数";
                oSheet.Cells(1,5).Value="正常类别人数";
                oSheet.Cells(1,6).Value="大学生类别人数";
                oSheet.Cells(1,7).Value="新居民类别人数";
                oSheet.Cells(1,8).Value="免缴类别人数";
                oSheet.Cells(1,9).Value="福利院类别人数";
                oSheet.Cells(1,10).Value="正常支付人数(按集中金额)";
                oSheet.Cells(1,11).Value="全额支付人数(按集中金额)";
                oSheet.Cells(1,12).Value="总计支付人数(按集中金额)";
                oSheet.Cells(1,13).Value="免征支付人数(零缴费)";
                oSheet.Cells(1,14).Value="退费人数";
                oSheet.Cells(1,15).Value="个人支付金额";
                oSheet.Cells(1,16).Value="政府补助金额";
                oSheet.Cells(1,17).Value="退费金额";
                oSheet.Cells(1,18).Value="合计金额";
                var j=1;
                for(var i=0;i<gridItemStore.data.length;i++){    	
                					
                	oSheet.Cells(j+1,1).Value=gridItemStore.data.itemAt(i).data['eac130']; 
                	oSheet.Cells(j+1,2).NumberFormatLocal="@";
                	oSheet.Cells(j+1,2).Value=gridItemStore.data.itemAt(i).data['aab001'];
               	 	oSheet.Cells(j+1,3).Value=gridItemStore.data.itemAt(i).data['aab004'];
                	oSheet.Cells(j+1,4).Value=gridItemStore.data.itemAt(i).data['zfzrs'];
                	oSheet.Cells(j+1,5).Value=gridItemStore.data.itemAt(i).data['zcrs'];
                	oSheet.Cells(j+1,6).Value=gridItemStore.data.itemAt(i).data['dxsrs'];
                	oSheet.Cells(j+1,7).Value=gridItemStore.data.itemAt(i).data['xjmrs'];
                	oSheet.Cells(j+1,8).Value=gridItemStore.data.itemAt(i).data['mzrs'];
                	oSheet.Cells(j+1,9).Value=gridItemStore.data.itemAt(i).data['flyrs'];
                	oSheet.Cells(j+1,10).Value=gridItemStore.data.itemAt(i).data['zcjfrs'];
                	oSheet.Cells(j+1,11).Value=gridItemStore.data.itemAt(i).data['qejfrs'];
                	oSheet.Cells(j+1,12).Value=gridItemStore.data.itemAt(i).data['jfzrs'];
                	oSheet.Cells(j+1,13).Value=gridItemStore.data.itemAt(i).data['mjfry'];
                	oSheet.Cells(j+1,14).Value=gridItemStore.data.itemAt(i).data['tfrs'];
                	oSheet.Cells(j+1,15).Value=gridItemStore.data.itemAt(i).data['grjfze'];
                	oSheet.Cells(j+1,16).Value=gridItemStore.data.itemAt(i).data['zfbzze'];
                	oSheet.Cells(j+1,17).Value=gridItemStore.data.itemAt(i).data['tfje'];
                	oSheet.Cells(j+1,18).Value=gridItemStore.data.itemAt(i).data['hjje'];
                	j++;                	 
                }
                oXL.Visible = true; 
                oXL.UserControl   =   true;    
                var fname = oXL.Application.GetSaveAsFilename("閿熺即鍑ゆ嫹閿熸枻鎷锋伅excel.xls", "Excel Spreadsheets (*.xls), *.xls");  
            	oWB.SaveAs(fname);  
            	oWB.Close();  
            	oXL.Quit();  
            	idTmr = window.setInterval("Cleanup();", 1);
			}else{
  		      var table="<table><tr><td>镇街道</td><td>单位编码</td><td>单位名称</td><td>总人数</td><td>正常类别人数</td><td>大学生类别人数</td><td>新居民类别人数</td><td>政府补助金额</td>"; 
    		  table="<td>福利院类别人数</td><td>正常支付人数(按集中金额)</td><td>全额支付人数(按集中金额)</td><td>总计支付人数(按集中金额)</td><td>免征支付人数(零缴费)</td><td>退费人数</td><td>个人支付金额</td><td>政府补助金额</td><td>退费金额</td><td>合计金额</td></tr>"; 
    		  var j=1;
    		  for(var i=0;i<gridItemStore.data.length;i++){
    		  
    		   		table+="<tr>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['eac130']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aab001']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['aab004']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['zfzrs']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['zcrs']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['dxsrs']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['xjmrs']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['mzrs']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['flyrs']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['zcjfrs']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['qejfrs']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['jfzrs']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['mjfry']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['tfrs']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['grjfze']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['zfbzze']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['tfje']+"</td>";
    		   		table+="<td>"+gridItemStore.data.itemAt(i).data['hjje']+"</td></tr>";
    		   		
    		  }	
    		  table+="</table>";
//    		  var uri = 'data:application/vnd.ms-excel;base64,',
    		  template = '<html xmlns:o="urn:schemas-microsoft-com:office:office" xmlns:x="urn:schemas-microsoft-com:office:excel" xmlns="http://www.w3.org/TR/REC-html40"><head><!--[if gte mso 9]><xml><x:ExcelWorkbook><x:ExcelWorksheets><x:ExcelWorksheet><x:Name>{worksheet}</x:Name><x:WorksheetOptions><x:DisplayGridlines/></x:WorksheetOptions></x:ExcelWorksheet></x:ExcelWorksheets></x:ExcelWorkbook></xml><![endif]--></head><body>'+table+'</body></html>';
    		  var uri = 'data:application/vnd.ms-excel;charset=utf-8,' + encodeURIComponent(template);

			  var link = document.createElement("a");
              link.href = uri;

             link.style = "visibility:hidden";
             link.download = "缴费信息.xls";

             document.body.appendChild(link);
             link.click();
             document.body.removeChild(link);
            }			
	}
	function Cleanup() {
            window.clearInterval(idTmr);
            CollectGarbage();
        }
 

