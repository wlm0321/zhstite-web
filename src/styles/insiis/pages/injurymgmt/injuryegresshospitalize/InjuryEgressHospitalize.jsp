<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<html> 
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>转院就医登记</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="queryInfoStub.js"></script>
<script type="text/javascript" src="InjuryEgressHospitalize.js"></script>
</head>
<body>
<odin:base> 


<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true" fn="save"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true" fn="deleteInfo" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<tags:BasicInjuryInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>
<odin:form styleId="aa" action="/com/insigma/siis/local/module/injurymgmt/injuryegresshospitalize/SaveAction.do?method=save" method="post">
<odin:hidden property="aaz308"/>
<odin:hidden property="aaz127"/>
<odin:hidden property="aac003"/>
<odin:hidden property="flag"/>
<odin:hidden property="eac001"/>
<odin:hidden property="aka121"/>
<odin:hidden property="aka120"/>
<odin:groupBox title="转院信息" property="groupBox">
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
<table>
   	  	<odin:select property="aae044" hideTrigger="true" displayField="value" minChars="2" onchange="getInfo"    onblur="oncle(this)"
			     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showValueAndFilterCodeFtl" size="65" label="&nbsp;转出医院"></odin:select>	
		<odin:textEdit property="aaz286" size="30"></odin:textEdit>
   	 	<td>&nbsp;&nbsp;<a href=javascript:openQuery();><font size="2">高级</font></a></td>

  </table>
  <table> 			  
      	<odin:select property="akc1721" hideTrigger="true" displayField="value" minChars="2" onchange="getInfo1"   
			     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showValueAndFilterCodeFtl" size="65" required="true" label="转入医院"></odin:select> 	
		<odin:textEdit property="aaz294" size="30"></odin:textEdit>	
   	 	<td>&nbsp;&nbsp;<a href=javascript:queryHospt();><font size="2" >高级</font></a></td> 
  </table>
  <table>  
   <tr>
     	<odin:select property="aka1201" displayField="value" minChars="2" onchange="getInfo2"  url="/com/insigma/siis/local/module/common/search/SearchDiseaseAction.do?method=searchDisease" editor="true" tpl="odin.showValueAndFilterCodeFtl" hideTrigger="true" size="40" label="疾病名称"></odin:select>
    	<td>&nbsp;&nbsp;<a href=javascript:openDiseaseInfoCommonQuery();><font size="2">高级</font></a></td> 
   </tr>
   <tr>
       	<odin:dateEdit property="alc020"  required="true" label="事故发生时间" onkeydown="doTab(this)" required="true" onblur="doTime(this)" size="17"/>
   	   	<odin:dateEdit property="aae030"  required="true" label="备案登记时间" onkeydown="doTab(this)" required="true" onblur="doTime(this)" size="17"/>
     	<odin:dateEdit property="aae031" label="失效时间" onkeydown="doTab(this)"  onblur="doTime(this)" size="17"/>
   </tr>
   <tr>
       	<odin:select property="alc080" label="转院范围"  required="true"  codeType="alc080" onchange="setaaa025"/>
       	<odin:select property="aaa025" label="转入地"  required="true"  onchange="setaaa020" codeType="aaa025" />
       	<odin:select property="aaa020" label="具体城市"  required="true" codeType="aaa020" />
   </tr>
   <tr>    
  		<odin:select property="aka083" label="转院类型"  required="true"  filter=" aaa102 in (32,35)" codeType="aka083" />
  		<odin:select property="akf001" label="转出科室"  codeType="AKF001" />
     	<odin:textEdit property="eke072"   label="主治医生"  />
  </tr>
     	<odin:textEdit property="aae190" label="病情摘要" size="74" colspan="6"/>
   
    
			   	
	   	<tr>
			<odin:hidden property="akc172"/>
		   	<odin:hidden property="akb020"/>    
		   	<odin:hidden property="akb0201"/> 
		    <odin:hidden property="aac001"/>
		    <odin:hidden property="aae030s"/>
		    <odin:hidden property="aae031s"/>
	     </tr>
	</table>
</table>
</odin:groupBox> 
</odin:form>
<odin:gridSelectColJs name="aae011" codeType="AAE011"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae016" codeType="aae016"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akf001" codeType="AKF001"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka083" codeType="AKA083"></odin:gridSelectColJs>
<odin:gridSelectColJs name="alc080" codeType="ALC080"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa025" codeType="AAA025"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa020" codeType="AAA020"></odin:gridSelectColJs>
<odin:editgrid property="grid1" sm="checkbox" beforeedit="checkItem" autoFill="false" rowDbClick="doDbClick" title="登记明细信息" collapsible="false" width="780" height="200">
<odin:gridJsonDataModel>

	  <odin:gridDataCol name="aaz308" />
	  <odin:gridDataCol name="aaz127" />
	  <odin:gridDataCol name="alc080" />
	  <odin:gridDataCol name="aaa025" />
	  <odin:gridDataCol name="aaa020" />
	  <odin:gridDataCol name="aae030" />
	  <odin:gridDataCol name="aae031" />
	  <odin:gridDataCol name="alc020" />
	  <odin:gridDataCol name="aaz286" />
	  <odin:gridDataCol name="akb041" />
	  <odin:gridDataCol name="aaz294" />
	  <odin:gridDataCol name="ake017" />
	  <odin:gridDataCol name="akc172" />
	  <odin:gridDataCol name="aka120" />
	  <odin:gridDataCol name="aka121" />
	  <odin:gridDataCol name="akf001" />
	 <odin:gridDataCol name="aae011" />
	 <odin:gridDataCol name="aae016"  isLast="true"/>
	
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	  <odin:gridColumn  header="申请单号" dataIndex="aaz308" hidden="false" width="70"/>
      <odin:gridColumn  header="审核状态" dataIndex="aae016"  hidden="true" codeType="aae016" editor="select"  width="60"/>
	  <odin:gridColumn  header="转出类型" dataIndex="alc080"  width="70" codeType="alc080" edited="false" editor="select"/>
	  <odin:gridColumn  header="转入地" dataIndex="aaa025"  width="70" codeType="aaa025" edited="false" editor="select"/>
	  <odin:gridColumn  header="具体城市" dataIndex="aaa020"  width="70" codeType="aaa020" edited="false" editor="select"/>

	  <odin:gridColumn  header="备案登记时间" dataIndex="aae030"  width="80"/>
	  <odin:gridColumn  header="失效时间" dataIndex="aae031" width="80"/>
	  <odin:gridColumn  header="转出医院" dataIndex="aae044" hidden="true"  width="120"/>
	  <odin:gridColumn  header="" hidden="true" dataIndex="aaz286" width="100"/>
	  <odin:gridColumn  header="" hidden="true" dataIndex="akb041" width="100"/>
	  <odin:gridColumn  header="" hidden="true" dataIndex="aaz294" width="100"/>
	  <odin:gridColumn  header="" hidden="true" dataIndex="ake017" width="100"/>
	  <odin:gridColumn  header="转入医院" dataIndex="akc172" width="120"/>
	  <odin:gridColumn  header="医疗待遇申请类型" dataIndex="aka083"  codeType="aka083"  editor="select" edited="false"  width="120"/>
	  <odin:gridColumn  header="疾病编号" dataIndex="aka120" hidden="true" width="70"/>
	  <odin:gridColumn  header="疾病名称" dataIndex="aka121" width="70"/>
	  <odin:gridColumn  header="转出科室" dataIndex="akf001" codeType="AKF001" edited="false" editor="select" width="70"/>
	 
	  <odin:gridColumn  header="病情描述" dataIndex="aae190" width="120"/>
	  <odin:gridColumn  header="主治医生" dataIndex="eke072" width="80"/>
	  <odin:gridColumn  header="经办人" dataIndex="aae011" width="80"   codeType="aae011" editor="select" edited="false"  isLast="true" />
	 
	</odin:gridColumnModel>
	<odin:gridJsonData>
				{
			        data:[]
			    }
	</odin:gridJsonData>
</odin:editgrid>
<BR>

<script>
	Ext.onReady(function(){
		var nowDate=new Date();
		var abc=nowDate.format("Y-m-d");
		document.all.aae030.value=abc;

	});
 
 function oncle(obj){
 
if(obj.value==""){
document.all.aaz286.value=""; 
odin.setSelectValue("aae044","");



  }
}
 
</script>
 </odin:base>
</body>
</html>

