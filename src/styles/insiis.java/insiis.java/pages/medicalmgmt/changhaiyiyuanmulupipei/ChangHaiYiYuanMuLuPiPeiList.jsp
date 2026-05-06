<%@ page language="java" contentType="text/html; charset=GBK"
	pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>匹配目录信息</title>
<odin:head />


</head>
<script type="text/javascript">
	function doTime(obj){
		var thisTime = obj.value.replace(/-/g,"");
		if(thisTime==""){
			obj.value="";
		}else{
			obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
		}	
	}

	function doAae031(obj){
		doTime(obj);
		if(obj.value==""){
			return false;
		}
	 	if(obj.value<document.all.aae030.value){
	 		alert("开始时间不能大于结束时间！");
	 		obj.value="";
	 	}
}

	function doTab(obj){
		if(window.event.keyCode == "0x09"){
			doTime(obj);
		}
	}


		 function save(){
//		 if(!document.all.aae031.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
//		 	alert("失效时间不可为空");
//		 }
//		 else if (document.all.eaz002.value!='0'){
//		  alert("该药品已审核");
//		 }else 
		if(!document.all.ake001.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
		 alert("请输入中心编码");
		 }else if(document.all.aae030.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
		 var dto={};
		 dto.aae030=document.all.aae030.value;
		 dto.aae031=document.all.aae031.value;
		 dto.ake001=document.all.ake001.value;
		  window.returnValue=dto;
		  window.close();
		 }else{
		 alert("请输入开始时间");
		 }
		 }
		 function getInfo(record,index){	
		 	 document.getElementById('ake001_intelligentSearch_InputBox').value =record.ake001;
		  	document.all.ake001.value =record.ake001;
		  	   odin.setSelectValue("ake002",record.ake002); 
		  }
		 function savenopass(){
		  if(!document.all.aae031.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
		 	alert("失效时间不可为空");
		  }
//		  else if (document.all.eaz002.value!='0'){
//		  alert("该药品已审核");
//		 }
		 else { var dto={};
		  dto.aae030=document.all.aae030.value;
		 dto.aae031=document.all.aae031.value;
		  dto.saveno='1';
		  window.returnValue=dto;
		  window.close();
		 }
		 }		  
function special(){
 if(!document.all.ake001.value||document.all.ake001.value=="null"){
 alert("请选择项目");
return;
}
if(document.all.ake003.value=='1'){ 
		var obj ={};
		obj.biaoji="1";
		obj.xianshi="1";
		obj.ake001=document.all.ake001.value;
		obj.MDParam = MDParam;		 
 		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/medicinecatalogmgmt/MedicineCatalogMgmt_info1.jsp",obj,"help:no;status:yes;dialogWidth:52;dialogHeight:46");


}
if(document.all.ake003.value=='2'){
	var obj ={};
		obj.biaoji="1";
		obj.xianshi="1";
		obj.ake001=document.all.ake001.value;
		obj.MDParam = MDParam;
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/treatmentcatalogmgmt/TreatmentCatalogMgmt_info.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:38");	

}
}
</script>
<body>
<odin:MDParam></odin:MDParam>

<odin:base>
	<odin:groupBox title="目录明细信息">

		<table border="0" id="myform" align="center" width="100%"
			cellpadding="0" cellspacing="0">
			<tr>
				<odin:textEdit property="aae044" size="21" label="医院名称"
					readonly="true" colspan="2">
				</odin:textEdit>

				<odin:dateEdit property="aae030" onkeydown="doTab(this)"
					onblur="doTime(this)" label="生效时间" required="true" size="13"
					colspan="2" />

				<odin:dateEdit property="aae031" onkeydown="doTab(this)"
					onblur="doAae031(this)" label="失效时间" required="true" colspan="2"
					size="13" />
			</tr>
			<tr>
				<td colspan="6">
				<table>
					<td width="10"></td>
					<td style="font-size: 12px" align="right">中心编码&nbsp;</td>
					<td>
					<table>
						<tr>
							<td><tags:IntelligentSeach property="ake001"
								showColHeads="中心编码:120,中心名称:150,剂型:100,收费等级:90,类别:70,产地:200"
								emptyText="中心名称/中心编码/助记码" minChars="2" onselect="getInfo" width="370"
								listWidth="700" pageSize="5" displayField="ake001"
								showColNames="ake001,ake002,aka070,aka065,aka063,eke001"
								dataColNames="ake001,ake002,aka070,aka065,aka063,aka020,aka021,eke001"
								queryClass="/com/insigma/siis/local/module/medicalmgmt/changhaiyiyuanmulupipei/SearchMedicineAction.do?method=searchMedicine" /></td>
							<td width="42"></td>
							<td><odin:hidden property="ake001" /> <odin:select
								property="ake002" hideTrigger="true" label="中心目录"
								readonly="true" size="30" colspan="2">
							</odin:select></td>
						</tr>
					</table>
					</td>
				</table>
				</td>
			</tr>
			<tr>
				<odin:select property="ake003" codeType="ake003" label="目录类别"
					readonly="true" colspan="2" size="17" />

				<odin:textEdit property="ake005" size="17" label="医院目录编码"
					readonly="true" colspan="2">
				</odin:textEdit>
				<odin:textEdit property="ake006" size="17" label="医院目录"
					readonly="true" colspan="2">
				</odin:textEdit>
				<odin:hidden property="eaz002" />
			</tr>
			<tr>
				<odin:textEdit property="aka074" size="21" label="规格"
					readonly="true" colspan="2">
				</odin:textEdit>
				<odin:textEdit property="aka070" size="17" label="剂型"
					readonly="true" colspan="2">
				</odin:textEdit>
				<odin:textEdit property="aka052" size="17" label="单位"
					readonly="true" colspan="2">
				</odin:textEdit>

			</tr>
			<tr>
				<odin:textEdit property="aka068" size="21" label="价格"
					readonly="true" colspan="2">
				</odin:textEdit>
				<odin:textEdit property="eke001" size="62" label="产地"
					readonly="true" colspan="4">
				</odin:textEdit>

			</tr>
			<tr>
				<td colspan="1"></td>
				<td colspan="1" align="left" colspan="1"><odin:button text="确定"
					property="chaxun" handler="save" /></td>
				<td colspan="1"></td>
				<td align="left" colspan="1"><odin:button text="目录详细"
					handler="special" /></td>
				<td colspan="1"></td>
				<td align="left" colspan="1"><odin:button text="审核不通过"
					property="chaxun1" handler="savenopass" /></td>

				<odin:hidden property="aae011" />
				<odin:hidden property="aae036" />
			</tr>

		</table>
	</odin:groupBox>
	<script><!--
Ext.onReady(function(){	
	//	var date=SysParam.sysdate;
	//	var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	//	var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	//	var sysdate=date.getFullYear()+"-"+(mm)+"-"+dd;		
    var obj = window.dialogArguments;
		 document.all.aae030.value=obj.aae030;
		 if(obj.aae031!=null){ 
		  document.all.aae031.value=obj.aae031;
  }
	 document.all.aae044.value=obj.aae044;
	 odin.setSelectValue("ake003",obj. ake003); 
	 document.all.ake006.value=obj.ake006;
	 document.all.ake005.value=obj.ake005;
	 document.all.eaz002.value=obj.eaz002;
	 if(obj.ake001){
 	 document.getElementById('ake001_intelligentSearch_InputBox').value =obj.ake001;
	 }
	 document.all.ake001.value =obj.ake001;
	   odin.setSelectValue("ake002",obj. ake002);  
	  if(obj.aka074!=null){
	   document.all.aka074.value=obj.aka074;
	  }
	   if(obj.aka070!=null){
	   document.all.aka070.value=obj.aka070;
	 }
	   if(obj.aka052!=null){
	     document.all.aka052.value=obj.aka052;
	     }
	      if(obj.aka068!=null){
	     document.all.aka068.value=obj.aka068;
	     }
	      if(obj.eke001!=null){
	     document.all.eke001.value=obj.eke001;
	     }
	      
	     document.all.aae011.value=obj.aae011;
	    
	     document.all.aae036.value=obj.aae036;
	   //  if(obj.eke110!=null){
	   //  document.all.eke110.value=obj.eke110;
	   //  }
	    //  if(obj.aae035!=null){
	    // document.all.aae035.value=obj.aae035;
	   //   }
	    
	     if(  obj.chaxun == 'chaxun'){
	    document.getElementById("chaxun1").style.display="none";    
	 	document.getElementById("chaxun").style.display="none";     
	    }      
	});
--></script>
</odin:base>
</body>
</html>
<tags:SysParam />

