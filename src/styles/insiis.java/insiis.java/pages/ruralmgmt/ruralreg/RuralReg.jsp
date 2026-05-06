<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>农保人员新增</title>
<odin:head/>

<script type="text/javascript" src="RuralReg.js"></script>
<script type="text/javascript" src="eac001VerifyStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/ruralmgmt/benefitconfirm/corpInfoSearchStub.js"></script>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<odin:keyMap property="testAddKey">
    <odin:keyMapItem key="W" alt="true"  fn="odin.openOpLogList"></odin:keyMapItem>
	<odin:keyMapItem key="S" alt="true"  fn="save" isLast="true"></odin:keyMapItem>
</odin:keyMap>

<odin:form action="/com/insigma/siis/local/module/ruralmgmt/ruralreg/SaveAction.do?method=save" method="post">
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
					<odin:textEdit property="eac001" label="社保编码" onchange="eac001Change()"/>	
		    		<odin:textEdit property="aac003" label="姓名" required="true"/>
		    		<odin:textEdit property="aae006" label="地址" />
		   		</tr>
		   		<tr>
		   			<odin:textIconEdit property="eab001" label="单位编码" iconClick="openCopInfoQuery" onchange="eab001Change()" required="true"/>
					<odin:textEdit property="aae044" label="单位名称" colspan="4" size="75"/>
		   		</tr>
				<tr>
					<odin:textEdit property="aae135" label="身份证号码" required="true"/>
		   			<odin:dateEdit property="aac006" label="出生日期" required="true" onchange="aac006Change(this)"/>
		   			<odin:select property="aac004" label="性别" codeType="aac004" required="true"/>
		   		</tr>
				<tr>
					<odin:numberEdit property="aae022" label="个人应缴金额" required="true" decimalPrecision="2" onchange="aae022Change()"/>	
		   			<odin:numberEdit property="aae024" label="财政应拨款金额" required="true" decimalPrecision="2" onchange="aae022Change()"/>
		   			<odin:numberEdit property="aae058" label="总金额" required="true" decimalPrecision="2" />
				</tr>
				<tr>
					<odin:numberEdit property="eae045" label="管理费" required="true" decimalPrecision="2" />	
		   			<odin:dateEdit property="eae046" label="缴费日期" required="true" onchange="eae046Change(this)"/>
		   			<odin:textEdit property="aae005" label="联系电话" />
				</tr>
				<tr>
					<odin:textEdit property="aae013" label="备注"/>
					<td width="60">
		   				<table>
		   					<tr>
		   						<td>
		   							&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
		   						</td>
		   						<td align="center" >
		   							<odin:button text="确 定" handler="doConfirm"/>
		   						</td>
		   					</tr>
		   				</table>
		   			</td>
		   			<td colspan="5">
		   				<table id="aaa" style="display: none;" cellpadding="0" cellspacing="0" width="100%">
		   	 	 			<tr>
		   	 	 				<td>
		   	 	 					<div style="color:red;font-size:12">&nbsp; * 注意:该人员有多条缴费记录！</div>
		   	 	 				</td>
		   					</tr>
		   				</table>
					</td>			
				</tr>
		   </table>
		</odin:groupBox>
	</td>
  </tr>

  <tr>
	<td>
		<odin:gridSelectColJs name="aac004" codeType="aac004" ></odin:gridSelectColJs>  
		
		<odin:toolBar property="myToolBar">
 			<odin:fill></odin:fill>	
 			<odin:buttonForToolBar text="删除(<U>D</U>)" handler="doDelete" iconCls="iconToolBarBtnRemove" isLast="true"/>
		</odin:toolBar>
	
		<odin:editgrid property="list" title="新增人员列表" topBarId="myToolBar" autoFill="false" width="778" height="250" sm="row">
			<odin:gridDataModel>
				<odin:gridDataCol name="aac001"/>
				<odin:gridDataCol name="eac001"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aac004"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="aaz001"/>
				<odin:gridDataCol name="eab001"/>
				<odin:gridDataCol name="aae044"/>
				<odin:gridDataCol name="aac006"/>
				<odin:gridDataCol name="aae006"/>
				<odin:gridDataCol name="aae022"/>
				<odin:gridDataCol name="aae024"/>
				<odin:gridDataCol name="aae058"/>
				<odin:gridDataCol name="eae045"/>
				<odin:gridDataCol name="eae046"/>
				<odin:gridDataCol name="aae005"/>
				<odin:gridDataCol name="aae013" isLast="true"/>
			</odin:gridDataModel>
			<odin:gridColumnModel>
 				<odin:gridRowNumColumn/>
				<odin:gridColumn  header="" dataIndex="aac001" width="70" hidden="true" edited="false"/>
				<odin:gridColumn  header="社保编码" dataIndex="eac001" width="100" edited="false"/>
				<odin:gridColumn  header="姓名" dataIndex="aac003" width="70" edited="false"/>
				<odin:gridColumn  header="性别" dataIndex="aac004" width="50" editor="select" codeType="AAC004" edited="false"/>
				<odin:gridColumn  header="证件号码" dataIndex="aae135" width="140" edited="false"/>
				<odin:gridColumn  header="" dataIndex="aaz001" width="70" hidden="true" edited="false"/>
				<odin:gridColumn  header="单位编码" dataIndex="eab001" width="80" edited="false"/>
				<odin:gridColumn  header="单位名称" dataIndex="aae044" width="140" edited="false"/>
				<odin:gridColumn  header="出生日期" dataIndex="aac006" width="80" edited="false"/>
				<odin:gridColumn  header="地址" dataIndex="aae006" width="100" edited="false"/>
				<odin:gridColumn  header="个人应缴金额" dataIndex="aae022" width="80" edited="false"/>
				<odin:gridColumn  header="财政应拨款金额" dataIndex="aae024" width="90" edited="false"/>
				<odin:gridColumn  header="总金额" dataIndex="aae058" width="80" edited="false"/>
				<odin:gridColumn  header="管理费" dataIndex="eae045" width="80" edited="false"/>
				<odin:gridColumn  header="缴费日期" dataIndex="eae046" width="80" edited="false"/>
				<odin:gridColumn  header="联系电话" dataIndex="aae005" width="140" edited="false"/>
				<odin:gridColumn  header="备注" dataIndex="aae013" width="100" edited="false" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
       				data:[]
   				}
			</odin:gridJsonData>		
		</odin:editgrid>
	</td>
  </tr>

<odin:hidden property="aac001"/><!-- 人员ID -->
<odin:hidden property="aaz001"/><!-- 单位ID -->

</table>

</odin:form>
</odin:base>
</body>
</html>

