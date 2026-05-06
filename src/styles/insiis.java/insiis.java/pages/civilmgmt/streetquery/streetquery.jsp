<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>--</title>
<odin:head/>
<script type="text/javascript" src="getinfoStub.js"></script>
<script type="text/javascript" src="streetquery.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="query" isLast="true"></odin:keyMapItem>
</odin:keyMap>



<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>

<tags:CivilInfo  onPersonSelected="doSelect" onPersonCleared="doReset"/>

<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>

	<odin:buttonForToolBar isLast="true" text="查询(<U>Q</U>)"  handler="query" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>



<table width="98%" align="center" >      
<tr>
	<td>
	   <odin:groupBox title="申请人收入基本信息" >
		   	<table width="100%"  cellpadding="0" cellspacing="0" >
		   	<odin:tabLayOut/>
				<tr> 
				
		   			 
		   			<odin:hidden property="aac001"  />
				</tr>
					 
					
		   		<tr>
		   		<odin:textEdit property="eac060"  label="领取养老金" readonly="true" ></odin:textEdit>
				<odin:textEdit property="eaa022" label="领取失业金"  readonly="true"  ></odin:textEdit>
				<odin:textEdit property="aic020" label="缴费基数" readonly="true"></odin:textEdit>
		   		</tr>
 
 		   		<tr>
		   		<odin:textEdit property="gf"  label="购房情况" readonly="true"  ></odin:textEdit>
				<odin:textEdit property="zfgjj" label="住房公积金情况"  readonly="true"  ></odin:textEdit>
				<odin:textEdit property="gsdj" label="工商登记情况" readonly="true"   ></odin:textEdit>
		   		</tr>
		   		
		   			<tr>
		   		<odin:textEdit property="car" label="车辆情况" readonly="true"  ></odin:textEdit>
		   		<odin:textEdit property="bank"  label="银行存款情况" readonly="true"  ></odin:textEdit>
				 
		   		</tr>
		   		</table>
		   		
		   		</odin:groupBox>
		</td>
		   		</tr>
		   		</table>


</odin:base>
</body>



<tags:SysParam/>
 
</html>

