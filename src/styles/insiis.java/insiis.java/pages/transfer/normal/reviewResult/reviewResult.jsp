<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
                
<%@page import="com.lbs.leaf.cp.util.SysUtil"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<%
	response.setHeader("Pragma","No-cache");
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>
            
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="reviewResult.js"></script>
<script type="text/javascript" src="getBptic87Stub.js"></script>
<script type="text/javascript" src="getaae270Stub.js"></script>

</head>
<body> 
<odin:base> 
<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/> 
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>	
	<odin:buttonForToolBar text="查询(<u>Q</u>)"  handler="query" iconCls="iconToolBarBtnQuery"/>	
	<odin:buttonForToolBar isLast="true" text="保存(<u>S</u>)"  handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<table>  
		<tr>
			<td height="26" >&nbsp;</td>
		</tr>
</table>
<odin:form action="/com/insigma/siis/local/module/transfer/reviewResult/SaveAction.do?method=save">
	<odin:groupBox title="查询信息" property="personel">
<odin:gridSelectColJs name="aab301f" codeType="AAA027" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab299f" codeType="AAA027" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae158f" codeType="AAE158" ></odin:gridSelectColJs>
	<odin:gridWithPagingTool  property='grid1' title="选择补发待遇项目" height='200' width='789' rowDbClick="getChangeInfo" pageSize='500'autoFill='false' url='/common/pageQueryAction.do?method=query'>
		<odin:gridJsonDataModel root='data' totalProperty='totalCount'>
	<odin:gridDataCol name="aaz341f" />
	<odin:gridDataCol name="aab301f" />
			<odin:gridDataCol name="aae408f" />
			<odin:gridDataCol name="aac003f" />
			<odin:gridDataCol name="aac002f" />
		    <odin:gridDataCol name="aac010f" />
		    <odin:gridDataCol name="aab300f" />
		    <odin:gridDataCol name="aae006f" />
		    <odin:gridDataCol name="aae005f" />
			<odin:gridDataCol name="aae036f" />
			<odin:gridDataCol name="aae158f" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	  <odin:gridRowNumColumn />
	<odin:gridColumn  header="系统跟踪流水号" dataIndex="aaz341f" width="100"/>
	<odin:gridColumn  header="转出地行政区划代码" dataIndex="aab301f" editor="select" codeType="AAA027" width="100"/>
			<odin:gridColumn  header="申请表编号" dataIndex="aae408f" width="80"/>
			<odin:gridColumn  header="姓名" dataIndex="aac003f" width="80"/>
			<odin:gridColumn  header="社会保障号" dataIndex="aac002f" width="80"/>
			<odin:gridColumn  header="户籍地址" dataIndex="aac010f" width="80"/>
			<odin:gridColumn  header="转出地社保机构名称" dataIndex="aab300f" width="80"/>
			<odin:gridColumn  header="转出地社保机构地址" dataIndex="aae006f" width="80"/>
			<odin:gridColumn  header="申请人联系电话" dataIndex="aae005f" width="80"/>
			<odin:gridColumn  header="经办时间" dataIndex="aae036f" width="80"/>
			<odin:gridColumn  header="业务状态" dataIndex="aae158f" width="80" hidden="true" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
			{ 'totalCount':0, 'data':[] }
</odin:gridJsonData>		
</odin:gridWithPagingTool>
	</odin:groupBox>
	<odin:groupBox title="转移信息" property="transferInfo">
		<table>
		    <tr>
		    <odin:textEdit property="aac002" label="社会保障号码"></odin:textEdit>
		    <odin:textEdit property="aac003" label="姓名"></odin:textEdit>
		    <odin:select property="aac004" label="性别" codeType="AAC004"></odin:select>
		    </tr>
			<tr>
				<odin:select property="aab299" label="转入地" codeType="AAA027"></odin:select>
				<odin:select property="aab301" label="转出地" codeType="AAA027"></odin:select>
				<odin:select property="aae140" label="转入地险种" codeType="AAE140"></odin:select>
			</tr>
			<tr>
	            <odin:select property="aae241" label="转出地险种" codeType="AAE140"></odin:select>
				<odin:select  property="aae540" label="审核结果" data="['0','不受理'],['1','受理']" onchange="aae540Onchange()" required="true"></odin:select>
				<odin:textEdit property="aae270" label="联系函编号"></odin:textEdit>
			</tr>
			<tr>				
				<odin:textEdit property="aae360" label="不受理原因"></odin:textEdit>
				<odin:textEdit property="aae011" label="经办人" value="<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>" required="true"></odin:textEdit>
				<odin:dateEdit property="aae036f" label="经办时间" required="true" onchange="changeaae036()"></odin:dateEdit>	
			</tr>
			<tr>
				<odin:textarea property="aae013" label="备注" colspan="4"></odin:textarea>
				<odin:hidden property="aae036"/>
				<odin:hidden property="aae408"/>
				<odin:hidden property="aaz341"/>
				<odin:hidden property="aae005"/>
				<odin:hidden property="str"/>
			</tr>
		</table>
	</odin:groupBox>
</odin:form>
</odin:base>
</body>
</html>

