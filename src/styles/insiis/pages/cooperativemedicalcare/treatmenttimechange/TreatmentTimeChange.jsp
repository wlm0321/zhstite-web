<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ taglib uri="/WEB-INF/sicp3.tld" prefix="sicp3"%>
<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>合作医疗人员待遇享受时间变更</title>
<odin:head/>
<odin:MDParam></odin:MDParam>

<script type="text/javascript" src="TreatmentTimeChange.js"></script>

</head>
<body>
<odin:base>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:separator />
	
	<odin:separator />
	<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave" />
	<odin:buttonForToolBar text="" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:keyMap property="testAddKey">
	<odin:keyMapItem key="S" alt="true" fn="save"></odin:keyMapItem>
	<odin:keyMapItem key="C" alt="true" fn="deleteInfo" isLast="true"></odin:keyMapItem>
</odin:keyMap>
<tags:BasicEmpInfo  onPersonSelected="checkRetrieAdminAudit" />
<odin:form   action="/com/insigma/siis/local/module/cooperativemedicalcare/treatmenttimechange/SaveAction.do?method=save" method="post">

<odin:hidden property="aac001"/>

<odin:hidden property="aka121"/> 
<odin:hidden property="aaz107"/>
<odin:hidden property="flag"/>
<odin:hidden property="flag1"/>
<odin:hidden property="aaz267"/>
<odin:hidden property="eac001"/>
<odin:hidden property="aac003"/>
<odin:hidden property="aaz308"/>
<odin:hidden property="ekz001"/>
<odin:hidden property="eka010"/>
<odin:hidden property="akc021"/>
<odin:hidden property="ekz004"/>
<odin:hidden property="aae030"/>
<odin:hidden property="aae031"/>

<odin:groupBox title="人员参保信息">
<table border="0" id="myform1" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
    <tr>
       <odin:select property="eac167" label="参保类型" codeType="EAC167" onchange="changeEac168"></odin:select>
	   <odin:select property="eac168" label="参保原因" codeType="EAC168" onchange="panduaneac168"></odin:select>
    </tr>
  </table>
</odin:groupBox>

<odin:groupBox title="人员待遇享受信息">
<table border="0" id="myform" align="center" width="98%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
    <tr>
       <odin:select property="aae140" codeType="AAE140" label="险种类型"    size="17"   readonly="true" editor="false"/>
       <odin:select property="eae020" codeType="EAE020" label="小险种类型"    size="17"  readonly="true" editor="false"/>
       <odin:select property="akc021" codeType="AKC021" label="人员类别"    size="17"  readonly="true"  editor="false"/>
    </tr>
    <tr>
       <odin:dateEdit property="aae030s" label="生效时间" onkeydown="doTab(this)"  colspan="2" onblur="doTime(this)" size="17"/>
       <odin:dateEdit property="aae031s"   label="失效时间" onkeydown="doTab(this)" colspan="2" onblur="doTime(this)" size="17" />
       <odin:select property="aae100" codeType="AAE100" label="当前有效标志"   size="17"  readonly="true" editor="false"/>
    </tr>
  </table>
</odin:groupBox>
</odin:form>
<odin:hidden property="grid1Data" />
<odin:gridSelectColJs name="aae140" codeType="AAE140"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="EAE020"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akc021" codeType="AKC021"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
<odin:editgrid property="grid1" sm="checkbox" beforeedit="checkItem" autoFill="false" url="/common/pageQueryAction.do?method=query" rowDbClick="doDbClick" title="人员享受信息" collapsible="false" width="785" height="200">
<odin:gridJsonDataModel id="id" root="data"  totalProperty="totalCount">
       <odin:gridDataCol name="aae140" />
	   <odin:gridDataCol name="eae020" />
	   <odin:gridDataCol name="akc021" />
	  <odin:gridDataCol name="aae030" />
	  <odin:gridDataCol name="aae031" />      
	  
	  <odin:gridDataCol name="aae100" />
	   <odin:gridDataCol name="aaz107" />
	
	  <odin:gridDataCol name="aka121" />
	    <odin:gridDataCol name="aka120" />
	  
	   <odin:gridDataCol name="ekz004" />
	  <odin:gridDataCol name="ake024" />
	  <odin:gridDataCol name="mbselect" isLast="true"/>
	
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>
	 
	  <odin:gridColumn  header="" hidden="true" dataIndex="ekz004" width="100"/>
	   <odin:gridColumn  header="险种类型" dataIndex="aae140"  width="100" codeType="aae140"  edited="false" editor="select"/>
 <odin:gridColumn  header="医保小险种类型" dataIndex="eae020"  width="100" codeType="eae020"  edited="false" editor="select"/>
  <odin:gridColumn  header="医疗人员类别" dataIndex="akc021"  width="90" codeType="akc021"  edited="false" editor="select"/>
	    <odin:gridColumn  header="" hidden="true" dataIndex="aaz267" width="100"/>
	  <odin:gridColumn  header="生效时间" dataIndex="aae030" width="100"/>
	  <odin:gridColumn  header="失效时间" dataIndex="aae031" width="100"/>
	  <odin:gridColumn  header="当前有效标志" dataIndex="aae100"  width="90" codeType="aae100"  edited="false" editor="select"/>
	  <odin:gridColumn  header="" hidden="true" dataIndex="mbselect" isLast="true" />
	 
	</odin:gridColumnModel>
	<odin:gridJsonData>
				{   
			        data:[]
			    }
	</odin:gridJsonData>
</odin:editgrid>

</odin:base>
  
</body>

