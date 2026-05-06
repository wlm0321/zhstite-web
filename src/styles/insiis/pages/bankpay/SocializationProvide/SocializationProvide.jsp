<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>社会化银行发放</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="SocializationProvide.js"></script>
<script type="text/javascript" src="sendbankStub.js"></script>
<script type="text/javascript" src="getBankInfoStub.js"></script>
<script type="text/javascript" src=getBankInfoSumStub.js></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/organizationmgmt/common/common.js"></script>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:ShortcutKey/>	
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar isLast="true" text=""  iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
	<odin:groupBox title="">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:hidden property="linkid"/>
				<odin:hidden property="aac001"/>
			</tr>
			<tr>
				<odin:select label="银行"  property="aae008" codeType="AAE008" filter="aaa102 in ('1000','3000','2000','2020','6000','9100')" required="true"></odin:select>
			    <odin:dateEdit label="开始时间" property="aae002" format="Ym" required="true"/>
			    <td><odin:button handler="queryBankInfo" text="查询"></odin:button></td>
				<td><odin:button handler="save" text="发送"></odin:button></td>
			</tr>
		</table>
	</odin:groupBox>
	
	<odin:groupBox title="查询数据">
		<table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			
			<tr>
				<odin:textEdit label="总人数"  property="sumpeople" ></odin:textEdit>
				<odin:textEdit label="总金额"  property="summoney" ></odin:textEdit>
			 	 <odin:hidden property=""/>
			</tr>
		</table>
	</odin:groupBox>
	
	<odin:gridSelectColJs name="aae008" codeType="AAE008"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="ead052" codeType="EAD052"></odin:gridSelectColJs>
	<odin:gridWithPagingTool property="queryList" topToolBar="myToolBar" title="银行代发信息表" isFirstLoadData="false" autoFill="false" 
	                         forceNoScroll="false" width="782" height="380" pageSize="100" 
	                         url="/com/insigma/siis/local/module/bankpay/SocializationProvide/GetBankInfoAction.do?method=getBankInfo" >
		<odin:gridJsonDataModel id="aac001" root="data" totalProperty="totalCount">
		  	<odin:gridDataCol name="aac003"/>
		  	<odin:gridDataCol name="aae135"/>
		  	<odin:gridDataCol name="aae008"/>
		  	<odin:gridDataCol name="ead052"/>
		  	<odin:gridDataCol name="eaz049"/>
		  	<odin:gridDataCol name="aae010"/>
		  	<odin:gridDataCol name="aae009"/>
		  	<odin:gridDataCol name="eac046"/>
		  	<odin:gridDataCol name="ead057"/>
		  	<odin:gridDataCol name="ead058" isLast="true"/>
		</odin:gridJsonDataModel>
		<odin:gridColumnModel>
		    <odin:gridColumn  header="人员ID"  dataIndex="aac001" width="80" hidden="true"/>
			<odin:gridColumn  header="姓名" dataIndex="aac003"  width="60"/>
			<odin:gridColumn  header="身份证号码"  dataIndex="aae135" width="120"/>
		  	<odin:gridColumn  header="代发银行行号" dataIndex="aae008" width="80" codeType="AAE008" edited="false" editor="select"/>
		  	<odin:gridColumn  header="发放类型" dataIndex="ead052" width="80" codeType="EAD052" edited="false" editor="select"/>
		  	<odin:gridColumn  header="开户银行名称" dataIndex="eaz049" width="100" />
		  	<odin:gridColumn  header="银行帐号" dataIndex="aae010" width="140" />
		  	<odin:gridColumn  header="银行账户名称" dataIndex="aae009" width="60" />
		  	<odin:gridColumn  header="金额" dataIndex="eac046"  width="80"/>
		  	<odin:gridColumn  header="发送时间" dataIndex="ead057"  width="80"/>
		  	<odin:gridColumn  header="平台流水号linkid" dataIndex="ead058" hidden="true" width="80" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
			{
				'totalCount':0,
		 		'data':[]	
			}
		</odin:gridJsonData>
	
	</odin:gridWithPagingTool>
		
	</odin:base>
<script>
	Ext.onReady(function(){	

		document.all.aae002.value=SysParam.opym;
	});
</script>
</body>
</html>
<tags:SysParam/>
<tags:SysCalControl/>

