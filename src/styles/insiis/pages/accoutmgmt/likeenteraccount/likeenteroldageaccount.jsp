<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>养老视同到帐处理</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="likeenteroldageaccount.js"></script>
<script type="text/javascript" src="getAaz159Stub.js"></script>
<script type="text/javascript" src="getAae140Stub.js"></script>
<script type="text/javascript" src="getOldAgeAccountDetailStub.js"></script>
</head>
<body>
<odin:base>
<tags:ShortcutKey/>
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar  text="清屏(<u>C</u>)" handler="clear" iconCls="iconToolBarBtnClearall" />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="查询(<u>Q</u>)"  handler="query" iconCls="iconToolBarBtnQuery"/>
	<odin:buttonForToolBar  text="执行(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave" isLast="true"/>
</odin:toolBar>
<table>
	<tr>
		<td height="26" >&nbsp;</td>
	</tr>
</table>
<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>

<% 
	com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
	String date = s.getOpym().toString();
%>
<odin:form   action="/com/insigma/siis/local/module/accoutmgmt/likeenteraccount/EnterAction.do?method=enter" method="post">
<odin:groupBox title="养老视同到帐"> 
  <table>
  	<tr><odin:textEdit  property="aac003" label="姓名"  disabled="true" />
  	<odin:select property="aae140" editor="false"  label="险种类型" required="true" invalidText="险种类型不能为空" onchange="change()"/>
  	<odin:dateEdit  property="aae228" label="到帐日期" required="true"  value="<%=date%>" format="Ym" invalidText="到帐日期不能为空"/></tr>
  	<odin:hidden property="aaz159"/>
  	<odin:hidden property="aac001"/>
  </table>
  </odin:groupBox>
</odin:form>
 <div id="div_grid1"></div>  
 		<odin:gridSelectColJs name="aaa119" codeType="AAA119" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aaa097" codeType="AAA097"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="eac074" codeType="EAC074"></odin:gridSelectColJs>
		<odin:editgrid autoFill="true" forceNoScroll="false"
			property="ic53list"  title="养老个人账户收入明细" width="800"
			height="300" applyTo="div_grid1"    >
			<odin:gridJsonDataModel id="id" root="data"
				totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="aaa119" />
				<odin:gridDataCol name="aae058" type="float" />
				<odin:gridDataCol name="aae021"  type="float"/>
				<odin:gridDataCol name="aae023"  type="float"/>
				<odin:gridDataCol name="aae025" type="float"/>
				<odin:gridDataCol name="aae027" type="float"/>
				<odin:gridDataCol name="aae029" type="float"/>
				<odin:gridDataCol name="aae228"    />
				<odin:gridDataCol name="aae003" />
				<odin:gridDataCol name="aae180" type="float"/>
				<odin:gridDataCol name="eac003" />
				<odin:gridDataCol name="eic004" />
				<odin:gridDataCol name="aaa097" />
				<odin:gridDataCol name="eac074" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn  header="账户类型" align="center"
					width="40" dataIndex="aaa119" editor="select" edited="false" codeType="AAA119"/>
				<odin:gridColumn header="总金额"  width="50" dataIndex="aae058" align="center" />
				<odin:gridColumn header="单位应缴划账户金额" width="90" align="center" dataIndex="aae021" />
				<odin:gridColumn header="个人应缴划账金额" width="90" required="true"
					align="center" dataIndex="aae023" />
				<odin:gridColumn header="财政应拨款划账户金额" width="90" required="true"
					dataIndex="aae025" align="center" hidden="true"/>
				<odin:gridColumn header="其他来源一应缴划账户金额" width="90" required="true"
					dataIndex="aae027" align="center" hidden="true"/>
				<odin:gridColumn header="其他来源二应缴划账户金额" width="90" required="true"
					dataIndex="aae029" align="center" hidden="true"/>
				<odin:gridColumn header="收入日期" width="50" required="true"
					dataIndex="aae228" align="center" />
				<odin:gridColumn header="对应费款所属期" width="50" align="center" dataIndex="aae003"  />
				<odin:gridColumn header="缴费基数" width="45" dataIndex="aae180" align="center" />
				<odin:gridColumn header="缴费月数" width="45" dataIndex="eac003" align="center" />
				<odin:gridColumn header="缴费指数" width="45" dataIndex="eic004" align="center" hidden="true" />
				<odin:gridColumn header="账户收支类型" codeType="AAA097" editor="select" edited="false" 
					width="65" align="center" dataIndex="aaa097" />
				<odin:gridColumn header="到账状态" codeType="EAC074" editor="select" edited="false" 
					width="55" align="center" dataIndex="eac074" isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
 			{
        		data:[]   
 			} 
			</odin:gridJsonData>
		</odin:editgrid>
</odin:base>
<script type="text/javascript">
 getAae140(MDParam.param1,getAae140Success,null);
</script>
</body>
</html>
<tags:SysCalControl/>

