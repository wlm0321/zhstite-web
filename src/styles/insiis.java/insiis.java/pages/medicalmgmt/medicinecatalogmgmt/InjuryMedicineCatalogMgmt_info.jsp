<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %> 
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>药品目录维护</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
</head>
<body>
<odin:base>
<script>
	var obj = window.dialogArguments;
	function getIme2()
    {	
    	var aka061;
    	aka061=document.all.aka061.value;
    	if(aka061!=""){ 
			getTyIme(aka061,getTyImeSuccess,null);
		}
    }
        function getTyImeSuccess(response){
        document.all.eke039.value=response.data.aka020;
        document.all.eke040.value=response.data.aka021;		
	}
	function checkAae030(obj){
		var ake010_str=document.all.aae030.value;
        if(controlDate(obj,ake010_str.length)==false){
        	document.all.aae030.value="";
        }
	}
		function checkAae031(obj){
		var ake010_str=document.all.aae031.value;
        if(controlDate(obj,ake010_str.length)==false){
        	document.all.aae031.value="";
        }
	}
	 function doSave(){
		alert('按钮单击事件触发！');     
	 }
	 function checkAke001(){
	 	if(document.all.ake001.value.length>11||document.all.ake001.value.length<11){
	 		alert("项目编码的长度必须为11位");  
	 		document.all.ake001.value="";
	 		return;  
	 	} 
	 }
	 function doInitWin(){
	 	if(obj.biaoji==1){
			var aaz231=obj.aaz231;			
			if(aaz231!=""){
				findAcountInfo(aaz231,queryMedInfoSuccess,null);
			}
		}else{
			var date=new Date();
			var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
			var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
			var sysdate=date.getFullYear()+mm+dd;	
			odin.addGridRowData('grid2',{aaz236:0,ekz018:'',eke007:'',eke008:'',aae030:sysdate,aae031:'',aae100:1});
		}
	}
	function queryMedInfoSuccess(response){
		document.all.aaz231.value = response.data.ka02List[0].aaz231;		
		document.all.ake001.value = response.data.ka02List[0].ake001;
		document.all.ake002.value = response.data.ka02List[0].ake002;
		document.all.aka061.value = response.data.ka02List[0].aka061;		
		document.all.aka020.value = response.data.ka02List[0].aka020;
		document.all.aka021.value = response.data.ka02List[0].aka021;
		odin.setSelectValue("aka065",response.data.ka02List[0].aka065);		
		var date1 = response.data.ka02List[0].aae030;
		var yy = date1.toString().substr(0,4);
		var mm= date1.toString().substr(4,2);
		var dd= date1.toString().substr(6);
		var sysdate=yy+"-"+mm+"-"+dd;
		document.all.aae030.value=sysdate;
		if(response.data.aae031==""){
			document.all.aae031.value="";	
		}
		else{
			var date2 = response.data.aae031;
			var yy = date2.toString().substr(0,4);
			var mm= date2.toString().substr(4,2);
			var dd= date2.toString().substr(6);
			var sysdate1=yy+"-"+mm+"-"+dd;
			document.all.aae031.value=sysdate1;
		}
		odin.setSelectValue("aka064",response.data.ka02List[0].aka064);
		odin.setSelectValue("aka063",response.data.ka02List[0].aka063);
		odin.setSelectValue("aka022",response.data.ka02List[0].aka022);	
			
		odin.setSelectValue("aka036",response.data.ka02List[0].aka036);
		odin.setSelectValue("aka031",response.data.ka02List[0].aka031);
		odin.setSelectValue("aka032",response.data.ka02List[0].aka032);			
		document.all.aka068.value = response.data.aka068;				
		document.all.aka052.value = response.data.ka02List[0].aka052;
		document.all.aka070.value = response.data.ka02List[0].aka070;
		document.all.eke039.value = response.data.ka02List[0].eke039;
		document.all.eke040.value = response.data.ka02List[0].eke040;
		document.all.aka074.value = response.data.ka02List[0].aka074;
		document.all.eke003.value = response.data.ka02List[0].eke003;
		document.all.eke004.value = response.data.eke004;
		odin.setSelectValue("eke001",response.data.ka02List[0].eke001);	
		odin.setSelectValue("ake004",response.data.ka02List[0].ake004);			
		odin.setSelectValue("aae100",response.data.ka02List[0].aae100);			
		document.all.eke005.value = response.data.ka02List[0].eke005;
		document.all.aae013.value = response.data.ka02List[0].aae013;
		
		var grid1Store=Ext.getCmp("grid1").store;
  		var grid1Data=new Array(response.data.ka21List.length);
  		for(var i=0;i<response.data.ka21List.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.eka018=(response.data.ka21List[i])[0];
  			grid1Data[i].data.aka057=(response.data.ka21List[i])[1];
  			grid1Data[i].data.aka053=(response.data.ka21List[i])[2];
  			grid1Data[i].data.eke006=(response.data.ka21List[i])[3];
  			grid1Data[i].data.aae030=(response.data.ka21List[i])[4];
  			grid1Data[i].data.aae031=(response.data.ka21List[i])[5];

  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
  		
  		var grid2Store=Ext.getCmp("grid2").store;
  		var grid2Data=new Array(response.data.ka22List.length);
  		for(var i=0;i<response.data.ka22List.length;i++){
  			grid2Data[i]=new Ext.data.Record({});
  			grid2Data[i].data.ekz018=(response.data.ka22List[i])[0];
  			grid2Data[i].data.eke007=(response.data.ka22List[i])[1];
  			grid2Data[i].data.eke008=(response.data.ka22List[i])[2];
  			grid2Data[i].data.aae100=(response.data.ka22List[i])[3];
  			grid2Data[i].data.aaz236=(response.data.ka22List[i])[4];
  			grid2Data[i].data.aae030=(response.data.ka22List[i])[5];
  			grid2Data[i].data.aae031=(response.data.ka22List[i])[6];
  		}  		
  		grid2Store.removeAll();
  		grid2Store.add(grid2Data);
  		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+mm+dd;	
  		odin.addGridRowData('grid2',{aaz236:0,ekz018:'',eke007:'',eke008:'',aae030:sysdate,aae031:'',aae100:1});	
		
	}
	function save1(){
		if(document.all.aka022.value=='0'){
			odin.getGridJsonData("grid2");	
			odin.submit(document.MedicineCatalogMgmtForm,doSuccess,null);
		}else{
			alert("没有权限操作该药品！");
		}			
	}
	
	function doSuccess(){
  		alert("保存成功");
  		odin.formClear(document.MedicineCatalogMgmtForm);
  		odin.ext.getCmp('grid2').store.removeAll();
  		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+mm+dd;
  		odin.addGridRowData('grid2',{aaz236:0,ekz018:'',eke007:'',eke008:'',aae030:sysdate,aae031:'',aae100:1});	
  	}
  	
  	function doAddRow(e){
  		var grid2Store=Ext.getCmp("grid2").store.data;
	    var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        var eke008_grid = rowData.get('eke008'); 
        var ekz018_grid = rowData.get('ekz018');
        var eke007_grid = rowData.get('eke007');
        var aae100_grid = rowData.get('aae100');
        if(field=='eke008'){
			var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+mm+dd;
  		odin.addGridRowData('grid2',{aaz236:0,ekz018:'',eke007:'',eke008:'',aae030:sysdate,aae031:'',aae100:1});	
        }
        if(field=='ekz018'||field=='eke007'||field=='aae100'){
		    if (odin.cueSelectArrayData.length > 0) {
				eval("window." + field + "_select = odin.cueSelectArrayData; ");
		    }
	        if(eval("window."+field+"_select")){
	            sel_data  = eval(field+"_select");
	            for(i=0;i<sel_data.length;i++){
	                if(sel_data[i][1] == value){
	                    grid.store.getAt(row).set(field,sel_data[i][0]);
	                }
	            }
	        }
        }
       
	}
</script>
<script type="text/javascript" src="getTyImeStub.js"></script>
<script type="text/javascript" src="findAcountInfoStub.js"></script>
<script type="text/javascript" src="getImeStub.js"></script>
<script type="text/javascript" src="MedicineCatalogMgmt_info.js"></script>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/medicinecatalogmgmt/SaveAction.do?method=save" method="post">
<br>
<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
   <tr>   
	 <odin:textEdit property="ake001" label="项目编码" required="true" />
	 <odin:textEdit property="ake002" label="商品名" required="true" onchange="getIme1()"/>
	 <odin:textEdit property="aka020" label="拼音简码" readonly="true"/>		 
   </tr>
   <tr>     	
   	 <odin:textEdit property="aka021" label="五笔简码" readonly="true"/> 
   	 <odin:textEdit property="aka061" label="通用名" onchange="getIme2()"/>	
     <odin:textEdit property="eke039" label="拼音简码" readonly="true"/>	
   </tr>
   <tr>
   	 <odin:textEdit property="eke040" label="五笔简码" readonly="true"/>
     <odin:dateEdit property="aae030" label="开始时间" onchange="checkAae030(this)" required="true"/>
     <odin:dateEdit property="aae031" label="结束时间" onchange="checkAae031(this)"/>
     
   </tr>
   <tr> 
     <odin:select property="aka064" codeType="AKA064" label="处方标志" />
     <odin:select property="aka065" label="自付分类" codeType="AKA065" required="true"/>  
     <odin:select property="aka063" codeType="AKA063" label="医疗发票类别" required="true"/>
 
   </tr>
   <tr> 
	 <odin:select property="aka022" codeType="AKA022" label="医疗工伤标志" disabled="true" required="true"/>	 
     <odin:select property="aka036" codeType="AKA036" label="限制使用标志" />
	 <odin:select property="aka031" codeType="AKA031" label="进口类标志" />
	 
   </tr>
   <tr> 
	 <odin:select property="aka032" codeType="AKA032" label="限制类标志" />
	 <odin:textEdit property="aka068" label="参考价格" />
   </tr>
   <tr> 
   	 <odin:textEdit property="aka052" label="单位" />  
     <odin:textEdit property="aka070" label="剂型" />
	 <odin:textEdit property="aka074" label="规格" />
	 
	 	
   </tr>
    <tr>   
	  
	 <odin:textEdit property="eke003" label="用法" />
	 <odin:textEdit property="eke004" label="使用频次" />
	 <odin:select property="eke001" codeType="EKE001" label="药品产地" />	
	 
   </tr>
   <tr>   
	 <odin:select property="ake004" label="产地属性" codeType="AKE004"/>	
	 <odin:textEdit property="eke005" label="批准文号" />	
    <odin:select property="aae100"  label="有效标志" codeType="AAE100" required="true"/> 
    
     
   </tr>

   <tr>  
   	 
     <odin:textEdit property="aae013" label="备注说明" value="" size="50" colspan="6"/>
     <odin:hidden property="aaz231"/>	
     <odin:hidden property="flag"/>	
   </tr>
   <tr>  
   	 <td></td>
     <td colspan="5" align="center">
     	<odin:gridSelectColJs name="ekz018" codeType="EKZ018"></odin:gridSelectColJs>
     	<odin:gridSelectColJs name="eke007" codeType="EKE007"></odin:gridSelectColJs>
     	<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>   	
     	<odin:editgrid property="grid2" afteredit="doAddRow" autoFill="false" width="550" height="150" title="支付限制信息">
		<odin:gridJsonDataModel>
		  <odin:gridDataCol name="aaz236" />
		  <odin:gridDataCol name="ekz018" />
		  <odin:gridDataCol name="eke007" /> 
		  <odin:gridDataCol name="eke008"/> 
		  <odin:gridDataCol name="aae030" />
		  <odin:gridDataCol name="aae031" /> 
		  <odin:gridDataCol name="aae100" isLast="true"/>                                          
		</odin:gridJsonDataModel>
		<odin:gridColumnModel> 
		  <odin:gridColumn  header="限额ID" hidden="true" dataIndex="aaz236" width="80" />    
		  <odin:gridColumn  header="限额人员类别" dataIndex="ekz018" codeType="EKZ018" editor="select" width="110"/>
		  <odin:gridColumn  header="限额类型" dataIndex="eke007" codeType="EKE007" editor="select" width="100"/>
		  <odin:gridColumn  header="限额" dataIndex="eke008" selectOnFocus="true" editor="number" width="80" />
		  <odin:gridColumn  header="开始时间" editor="number" minLength="8" maxLength="8" selectOnFocus="true" dataIndex="aae030" width="80" />
		  <odin:gridColumn  header="结束时间" editor="number" maxLength="8" minLength="8" selectOnFocus="true" dataIndex="aae031" width="80" />
		  <odin:gridColumn  header="有效标志" dataIndex="aae100" codeType="AAE100" editor="select" width="60" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			 	{
			        data:[]
			    }				
		</odin:gridJsonData>
		</odin:editgrid>
     </td>
	
  </tr>
   <tr>
     <td></td>
     <td colspan="5" align="right">
     	<odin:gridSelectColJs name="eka018" codeType="EKA018"></odin:gridSelectColJs>
     	<odin:grid property="grid1" autoFill="false" width="550" height="150" title="自负比例信息">
		<odin:gridJsonDataModel>
		  <odin:gridDataCol name="eka018" />
		  <odin:gridDataCol name="aka057" />
		  <odin:gridDataCol name="aka053" />   
		  <odin:gridDataCol name="eke006" />  
		  <odin:gridDataCol name="aae030" />
		  <odin:gridDataCol name="aae031" isLast="true"/>                                         
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>     
		  <odin:gridColumn  header="目录待遇类别" dataIndex="eka018" codeType="EKA018" editor="select" width="80"/>
		  <odin:gridColumn  header="自负比例" dataIndex="aka057" width="80"/>
		  <odin:gridColumn  header="复方自负比例" dataIndex="aka053" width="80"/>
		  <odin:gridColumn  header="进口自负比例" dataIndex="eke006" width="80" />
		  <odin:gridColumn  header="开始时间" dataIndex="aae030" width="80" />
		  <odin:gridColumn  header="结束时间" dataIndex="aae031" width="80" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			 	{
			        data:[]
			    }				
		</odin:gridJsonData>
		</odin:grid>
     </td>
   </tr> 
</table>





<br>
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
    <td></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"></td>
    <td width="40"><odin:button text="保存" handler ="save1" /></td>
   </tr>
</table> 
</odin:form> 
<script>   
Ext.onReady(function(){
	doInitWin();
});
</script>
<script>
	Ext.onReady(function(){
		odin.setSelectValue('aka022','0');
		odin.ext.getCmp('aka022_combo').disable(); 	
	});
</script>
</odin:base>
</body>
</html>

