<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>农保单位新增</title>
<odin:head/>

<script type="text/javascript" src="OrgInsureReg.js"></script>
<script type="text/javascript" src="eab001VerifyStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/ruralmgmt/orginsurereg/SaveAction.do?method=save" method="post">
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true" text="保存(<U>S</U>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>

<tags:SysParam/>

<table width="98%" align="center">
  <tr>
	<td>
	   <odin:groupBox title="基本信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
					<odin:textEdit property="eab001" label="单位编码" required="true" onchange="eab001Change()"/>	
		    		<odin:textEdit property="aae044" label="单位名称" colspan="4" size="76" required="true"/>
		   		</tr>
		   		<tr>
		   			<odin:select property="aab019" label="单位类型" codeType="AAB019" required="true" filter="aaa105='14'"/> 
		   			<odin:select property="eab009n" label="所属乡镇" codeType="EAB009N" required="true"/>
					<odin:textEdit property="aae004" label="联系人"/>
				</tr>
				<tr>
					<odin:textEdit property="aae005" label="联系电话" />
					<odin:textEdit property="aae006" label="地址"  />
					<odin:textEdit property="aae013" label="备注" />
				</tr>
		   </table>
		</odin:groupBox>
	</td>
</tr>
</table>

</odin:form>
</odin:base>
</body>
</html>

