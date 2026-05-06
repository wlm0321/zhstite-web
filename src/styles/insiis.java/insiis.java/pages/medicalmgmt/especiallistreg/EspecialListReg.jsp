<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%><html>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>特药特检特治登记</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="EspecialListReg.js"></script>
<script type="text/javascript" src="checkMsgStub.js"></script>
<script>  
	function qingKong(){
		odin.reset();
		}
</script>
</head>   
<body>
<odin:base>

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/especiallistreg/DoSaveAction.do?method=doSave" method="post">
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save"  />
	 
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
<tags:BasicEmpInfo onPersonSelected="checkRetrieAdminAudit" />
<odin:hidden property="aac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aae140"/>
<odin:hidden property="flag"/>
<odin:hidden property="aka120"/>
<odin:hidden property="aaz267"/>
<odin:hidden property="aaz107"/>
<odin:hidden property="aaz217"/>
<odin:hidden property="ake001"/>
<odin:hidden property="ake002"/>
<odin:groupBox title="住院信息">
<table>
<odin:tabLayOut />
<tr>

<odin:textEdit property="aka121" label="就诊疾病" readonly="true"  required="true" size="17" />
  <odin:select property="aae044" hideTrigger="true" displayField="value" minChars="2" onchange="getInfo" readonly="true" 
			     	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showValueAndFilterCodeFtl" size="21" required="true" label="申请医院">		   
   	  </odin:select>	
 <odin:textEdit property="aae030" label="入院时间" readonly="true"  required="true" size="21" />
</tr>
<tr>

<odin:textEdit property="akc190" label="门诊号"  readonly="true"   size="17" />
<odin:textEdit property="ake024" label="主要病情描述" readonly="true"    size="21" />
</tr>
</table>
</odin:groupBox>
<odin:groupBox title="登记信息">
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">

<tr>
 <odin:tabLayOut />
 <td colspan="2">
 
 <table><td width="21"></td>  
 <odin:select property="ake0011" displayField="value" minChars="2" onchange="getInfoYP"  codeType="AKE001_TJ" hideTrigger="true" size="21" required="true" label="社保目录名称"></odin:select>
   	 <td><a href=javascript:openQueryYP();><font size="2">高级</font></a></td>
 </table></td>  
 
   <odin:textEdit property="akc226" label="申请数量" required="true" size="21" />
  
  
   	
  
    
</tr>
     
  <tr>
    <odin:textEdit property="eke072" label="申请医生" size="21" />  
        <odin:textEdit property="akc030" label="申请原因"   size="21"   />  
    </tr> 
  

 

    
</table>
</odin:groupBox>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/especiallistreg/DoSaveAction.do?method=doSave" method="post">

<odin:grid autoFill="false" property="grid1" width="780" height="280" title="登记明细信息" collapsible="false" isFirstLoadData="false" >
<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount">
  <odin:gridDataCol name="aaz308" />

         <odin:gridDataCol name="eke130" />
	  <odin:gridDataCol name="aae044" />
	  <odin:gridDataCol name="aaz267" />


	  <odin:gridDataCol name="akc030" />
	  <odin:gridDataCol name="eke072" />
	  <odin:gridDataCol name="aka121" />
	  <odin:gridDataCol name="aka120" />
	  <odin:gridDataCol name="ake001" />
	  <odin:gridDataCol name="akc226" />
	  <odin:gridDataCol name="eke066" />	 
	  <odin:gridDataCol name="aae127" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
   <odin:gridColumn  header="" hidden="true" dataIndex="aaz308" width="70"/> 
	   <odin:gridColumn  header="申请目录" dataIndex="ake001" width="100"/>
	   <odin:gridColumn  header="申请数量" dataIndex="akc226" width="70"/>
	   <odin:gridColumn  header="核准数量" dataIndex="eke066"  width="70"/>
	    <odin:gridColumn  header="申请日期" dataIndex="aae127"  width="70"/>
	    <odin:gridColumn  header="申请医院" dataIndex="aae044" hidden="true"  width="100"/>
	  <odin:gridColumn  header="aaz267" hidden="true"  dataIndex="aaz267" width="100"/>
	  
	    <odin:gridColumn  header="申请原因" dataIndex="akc030" width="100"/>
	    <odin:gridColumn  header="主治医生" dataIndex="eke072"  width="100"/>
	    <odin:gridColumn  header="就诊疾病" dataIndex="aka121" width="100"/>
	    <odin:gridColumn  header="疾病编码" dataIndex="aka120" width="100"/>  
	   <odin:gridColumn  header="申请日期" dataIndex="aae127" isLast="true" width="100"/>
	
</odin:gridColumnModel>
	<odin:gridJsonData>
				{
			        data:[]
			    }
	</odin:gridJsonData>
</odin:grid>   

</odin:form>
</odin:base>
</body>
</html>

