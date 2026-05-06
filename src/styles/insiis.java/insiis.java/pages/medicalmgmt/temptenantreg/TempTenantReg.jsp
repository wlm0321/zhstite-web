<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<title>暂居外地登记</title>
<odin:head />
</head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="TempTenantReg.js"></script>
 
<script type="text/javascript" src="checkEgressregRegStub.js"></script>
<script type="text/javascript" src="getEgressregInfoStub.js"></script>
<script type="text/javascript" src="getKc48Stub.js"></script>
<script type="text/javascript" src="getEffectAae030Stub.js"></script>


<body>
<odin:base>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true" fn="doSave"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true" fn="deleteInfo" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<tags:BasicEmpInfo  onPersonSelected="checkRetrieAdminAudit" />
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="保存(<U>S</U>)" handler="doSave" iconCls="iconToolBarBtnSave"/>
	
	<odin:separator />
	<odin:buttonForToolBar  text="删除(<U>D</U>)"  handler="deleteInfo" iconCls="iconToolBarBtnRemove"/>
	
		<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>

<odin:form styleId="thisForm" action="/com/insigma/siis/local/module/medicalmgmt/temptenantreg/DoSaveAction?method=doSave" method="post">
<odin:groupBox title="暂居外地登记信息">
<table border="0" id="mytab1" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
  <tr>  
	 <odin:dateEdit property="aae0301"  label="开始时间" onkeydown="doTab(this)" onblur="getEffectAae0301(this)"  size="17"   />
	 <odin:textEdit property="aae030"  label="有效开始时间"  required="true" style="color:#FF0000;" readonly="true" size="21"/>
	 <odin:dateEdit property="aae031"  label="结束时间" onkeydown="doTab(this)" onblur="doAae031(this)"  size="17"/>
	
	 
<odin:hidden property="aae140"></odin:hidden>

   </tr>
 <tr>
 	  	  <odin:textEdit property="aae005"  maxlength="20" label="家属联系电话" onblur="isPhone()"   required="true" size="21" />
 <odin:textEdit property="aae004"  label="家属姓名" required="true" size="21" />     
  <odin:select property="eae055" codeType="EAE055" label="省" size="17"  required="true"  onchange="eae055Change"/>
    
   </tr>
  
  
    <tr> 
      <odin:select property="aaa170" codeType="EAE056" label="市" required="true" size="17"   colspan="2"/>  
	
      <odin:textEdit property="aae006"  label="安置地点"  required="true" size="71" colspan="4"/>


  		<odin:hidden property="akb040"  />
  		<odin:hidden property="aae013"  />
   </tr>
 	 <odin:hidden property="aaz308"/>
   
   	 <odin:hidden property="aaz071"/>
	 <odin:hidden property="aac001"/>
	 <odin:hidden property="aaz267"/>
	  <odin:hidden property="eae020"/>
	 <odin:hidden property="flag"/>
</table>
</odin:groupBox> 
<odin:groupBox title="登记明细信息">
<table border="0" id="mytab2" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
    <tr>
     <odin:textEdit property="akb021_1"  label="定点机构实际名称1"  required="true" size="67"/>  
       <odin:textEdit property="gaoji1" label="&nbsp;&nbsp;<a href=javascript:openOutMedOrgMgmtQuery1();>高级</a>" width="0" />					     		     		     
			   	 
	 <odin:hidden property="akb0201"/>
	 <td></td><td></td><td></td><td></td>
   </tr>
   <tr>
     <odin:textEdit property="akb021_2"  label="定点机构实际名称2"   size="67" />  
	 <odin:hidden property="akb0202"/>
	   <odin:textEdit property="gaoji2" label="&nbsp;&nbsp;<a href=javascript:openOutMedOrgMgmtQuery2();>高级</a>" width="0" />					     		     		     
			   	 
   
   </tr>
  <tr>
     <odin:textEdit property="akb021_3"  label="定点机构实际名称3"  size="67" />  
	 <odin:hidden property="akb0203"/>
	   <odin:textEdit property="gaoji3" label="&nbsp;&nbsp;<a href=javascript:openOutMedOrgMgmtQuery3();>高级</a>" width="0" />					     		     		     
			   	 
   
   </tr>
   <tr>
     <odin:textEdit property="akb021_4"  label="定点机构实际名称4"  size="67"/>   
     <odin:textEdit property="gaoji4" label="&nbsp;&nbsp;<a href=javascript:openOutMedOrgMgmtQuery4();>高级</a>" width="0" />					     		     		     
			   	 
	 <odin:hidden property="akb0204"/>
	   </tr>
   

</table>
</odin:groupBox> 
</odin:form>
<odin:gridSelectColJs name="aae016" codeType="aae016"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa170" codeType="EAE056"></odin:gridSelectColJs>
<odin:grid autoFill="false" property="grid1" width="780" height="200" title="暂居外地登记信息" rowDbClick="doDbClick" collapsible="false" isFirstLoadData="false" >
<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
  <odin:gridDataCol name="aaz267" />
  <odin:gridDataCol name="aaz308" />
  
  <odin:gridDataCol name="aae016" />
  <odin:gridDataCol name="aae030" />
  <odin:gridDataCol name="aae031" />
  <odin:gridDataCol name="aae006" />
  <odin:gridDataCol name="aaa170" />

  <odin:gridDataCol name="akb021_1" />
  <odin:gridDataCol name="akb0201" />  
  <odin:gridDataCol name="akb021_2" /> 
   <odin:gridDataCol name="akb0202" /> 
  <odin:gridDataCol name="akb021_3" />
   <odin:gridDataCol name="akb0203" />  
  <odin:gridDataCol name="akb021_4" /> 
   <odin:gridDataCol name="akb0204" /> 
  <odin:gridDataCol name="aae004" /> 
  <odin:gridDataCol name="aae005"  isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="" dataIndex="aaz267" hidden="true"  width="100"/>
  <odin:gridColumn  header="" dataIndex="aaz308" hidden="true"  width="100"/>
  <odin:gridColumn  header="审核状态" dataIndex="aae016"  hidden="true" codeType="aae016" editor="select"  width="60"/>
  <odin:gridColumn  header="开始日期" dataIndex="aae030"    width="100"/>
  <odin:gridColumn  header="终止日期" dataIndex="aae031"  width="100"/>
  <odin:gridColumn  header="安置地" dataIndex="aae006"   width="100"/>
  <odin:gridColumn  header="安置地行政区代码" dataIndex="aaa170" codeType="EAE056" editor="select"  width="120"/>

  <odin:gridColumn  header="定点机构实际名称1" dataIndex="akb021_1"  hidden="true"  width="100"/>
  <odin:gridColumn  header="定点机构1类型" dataIndex="akb0201"  hidden="true" width="100"/>
  <odin:gridColumn  header="定点机构实际名称2" dataIndex="akb021_2"  hidden="true" width="100"/>
    <odin:gridColumn  header="定点机构2类型" dataIndex="akb0202"  hidden="true" width="100"/>
  <odin:gridColumn  header="定点机构实际名称3" dataIndex="akb021_3"  hidden="true" width="100"/>
    <odin:gridColumn  header="定点机构3类型" dataIndex="akb0203"  hidden="true" width="100"/>
  <odin:gridColumn  header="定点机构实际名称4" dataIndex="akb021_4" hidden="true"  width="100"/>
    <odin:gridColumn  header="定点机构4类型" dataIndex="akb0204"  hidden="true" width="100"/>
      <odin:gridColumn  header="家属姓名" dataIndex="aae004"   width="100"/>
  <odin:gridColumn  header="家属联系电话" dataIndex="aae005"   width="100" isLast="true"/> 
</odin:gridColumnModel>
	<odin:gridJsonData>
				{
			        data:[]
			    }
	</odin:gridJsonData>
</odin:grid>   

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

