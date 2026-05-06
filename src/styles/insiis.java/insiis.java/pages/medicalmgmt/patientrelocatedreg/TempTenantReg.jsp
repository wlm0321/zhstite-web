<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<title>居住定点互认地区登记</title>
<odin:head />
</head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="getEffectAae030Stub.js"></script>
<script type="text/javascript" src="TempTenantReg.js"></script> 
<script type="text/javascript" src="checkPatRelRegStub.js"></script>
<script type="text/javascript" src="getHisPatientInfoStub.js"></script>
<script type="text/javascript" src="getKc49Stub.js"></script>

<script type="text/javascript" src="getAae005dyStub.js"></script>
<script type="text/javascript" src="getAae014ybStub.js"></script>
<script type="text/javascript" src="getEac101ybStub.js"></script>
<script type="text/javascript" src="getTelToAcc001Stub.js"></script>
<script type="text/javascript" src="getKc54Eac015Stub.js"></script>
<body>
<odin:base>
<br>
<br>
<tags:BasicEmpInfo  onPersonSelected="checkRetrieAdminAudit" />
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="新增(<U>S</U>)" handler="doSave" iconCls="iconToolBarBtnSave" />
	<odin:separator />
	<odin:buttonForToolBar text="更新(<U>S</U>)" handler="doUpdate" iconCls="iconToolBarBtnSave" />
	<odin:separator />
	<odin:buttonForToolBar  text="删除"  handler="deleteInfo" iconCls="iconToolBarBtnRemove"/>
	
		<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>

<odin:form styleId="thisForm" action="/com/insigma/siis/local/module/medicalmgmt/patientrelocatedreg/DoSaveAction.do?method=doSave" method="post">
<odin:groupBox title="互认地区登记信息">
<table border="0" id="mytab1" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
   <tr>  
	 <odin:dateEdit property="aae030"  label="开始时间" onkeydown="doTab(this)" size="17" />
	 <odin:dateEdit property="aae031"  label="结束时间" onkeydown="doTab(this)" onblur="doAae031(this)"  size="17"/>
     <odin:hidden property="aae140"></odin:hidden>

   </tr>
   <tr>
 	  <odin:select property="eae055" codeType="EAE055" label="省"  required="true"  size="17" onchange="eae055Change"/>
      <odin:select property="aaa170" codeType="EAE056" label="市" required="true" size="17"   colspan="2"/>  
 	  <odin:textEdit property="aae007"   label="邮政编码" maxlength="6" size="21"></odin:textEdit>
   </tr>
	<tr>
   	  <odin:textEdit property="aae006"  label="联系地址"  required="true" size="76" colspan="6"/>
   </tr>
    <tr>
    <odin:textEdit colspan="7" property="aae013" label="备注"  size="76" />
   </tr>
   <tr style="display:none"> 
      <odin:hidden property="ake004_1"/>
	  <odin:textEdit property="ake005_1" maxlength="30" label="本人联系电话" size="76"  colspan="4" readonly="true"/> 
   </tr>
   <tr style="display:none"> 
       <odin:textEdit property="ake004_2" label="家属姓名"  size="30"  readonly="true"/>
	   <odin:textEdit property="ake005_2" maxlength="20" label="家属电话" size="45"  colspan="4" readonly="true"/> 
   </tr>
   <tr style="display:none"> 
       <odin:textEdit property="ake004_3" label="家属姓名" size="30" readonly="true" />
	   <odin:textEdit property="ake005_3" maxlength="20" label="家属电话" size="45"  colspan="4" readonly="true"/> 
  	   <odin:hidden property="akb040"  />
   </tr>
   <tr>
	<odin:numberEdit property="eac101" label="医保联系手机" size="21" />
     <odin:textEdit property="aae0142" label="医保其他联系电话" size="40" />
   </tr> 
 	 <odin:hidden property="aaz308"/>
     <odin:hidden property="aka083"/>
   	 <odin:hidden property="aaz071"/>
	 <odin:hidden property="aac001"/>
	 <odin:hidden property="eac001"/>
	 <odin:hidden property="aac003"/>
	 <odin:hidden property="aaz267"/>
	 <odin:hidden property="eae020"/>
	 <odin:hidden property="flaglbf"/>
	 <odin:hidden property="flag"/>
</table>
<odin:gridSelectColJs name="aae016" codeType="aae016"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa170" codeType="EAE056"></odin:gridSelectColJs>
<odin:grid autoFill="false" property="grid1" width="780" height="200" title="互认地区登记信息" rowDbClick="doDbClick" collapsible="false" isFirstLoadData="false" >
<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
	<odin:gridDataCol name="aaz267" />
  	<odin:gridDataCol name="aaz308" />
  	<odin:gridDataCol name="aae016" />
  	<odin:gridDataCol name="aae030" />
  	<odin:gridDataCol name="aae031" />
  	<odin:gridDataCol name="aae006" />
  	<odin:gridDataCol name="aae007" />
  	<odin:gridDataCol name="aaa170" />
  	<odin:gridDataCol name="aae013" />
  	<odin:gridDataCol name="aae004" /> 
  	<odin:gridDataCol name="aae005"  isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	<odin:gridRowNumColumn />
  	<odin:gridColumn  header="" dataIndex="aaz267" hidden="true"  width="100"/>
  	<odin:gridColumn  header="" dataIndex="aaz308" hidden="true"  width="100"/>
  	<odin:gridColumn  header="审核状态" dataIndex="aae016"  hidden="true" codeType="aae016" editor="select"  width="60"/>
  	<odin:gridColumn  header="开始日期" dataIndex="aae030"    width="100"/>
  	<odin:gridColumn  header="失效日期" dataIndex="aae031"  width="100"/>
  	<odin:gridColumn  header="安置地" dataIndex="aae006"   width="100"/>
  	<odin:gridColumn  header="安置地邮政编码" dataIndex="aae007"   width="100"/>
  	<odin:gridColumn  header="安置地行政区代码" dataIndex="aaa170" codeType="EAE056" editor="select"  width="120"/>
  	<odin:gridColumn  header="备注" dataIndex="aae013"   width="100"/>
	<odin:gridColumn  header="家属姓名" dataIndex="aae004"  hidden="true"  width="80"/>
  	<odin:gridColumn  header="家属联系电话" dataIndex="aae005"  hidden="true"   width="100" /> 
  	<odin:gridColumn  header="经办人" dataIndex="aae011"  width="80" /> 
  	<odin:gridColumn  header="经办时间" dataIndex="aae036" editor="date" width="100" isLast="true"/> 
</odin:gridColumnModel>
	<odin:gridJsonData>
				{
			        data:[]
			    }
	</odin:gridJsonData>
</odin:grid>   
</odin:groupBox>
<odin:groupBox title="其他部门共享信息">
<table border="0" id="myform2" align="center" width="98%"  cellpadding="0" cellspacing="0">
   <tr>
	 <odin:textEdit property="tel" label="绑定手机" size="21" readonly="true"/>
     <odin:textEdit property="aae005dy" label="养老待遇联系电话" size="21" readonly="true"/>	
   </tr>  
</table>
</odin:groupBox>  
</odin:form>
</odin:base>
<script>
	Ext.onReady(function(){
	    document.all.aac001.value='<%=request.getParameter("aac001")%>';
	    var aac001=document.all.aac001.value;
	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }	
	});
</script>
</body>
</html>

