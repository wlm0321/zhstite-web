<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<% 
	com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
	String date = s.getOpym().toString();
	String year = date.substring(0, 4);
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>大学生批量参保</title>
<odin:head></odin:head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src=UndergraduateBatchInsure.js></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
</head>
<body>
<odin:base>
<odin:form action="/com/insigma/siis/local/module/undergraduatemgmt/undergraduatebatchinsure/SaveAction.do?method=save" method="post">
<br><table><tr><td height="8"></td></tr></table>
<tags:ShortcutKey/>	
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text="" />
	<odin:fill />
	<odin:opLogButtonForToolBar />
	<odin:buttonForToolBar text="打印未参保人员" handler="print" iconCls="iconToolBarBtnSave"/>
	<odin:buttonForToolBar isLast="true"  text="保存" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
	<odin:groupBox title="学校">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:dateEdit property="aae001" label="年度" format="Y" value="<%=year %>"></odin:dateEdit>
				<odin:select property="eac116" label="学校" codeType="EAC116"></odin:select>
			</tr>
			<tr>
			<td colspan="6">
				<table>
					<tr>
						<td>
							<input type="file" id="upfile" name="upfile" size="70" onchange="excuteExcel()"/>
						</td>
					</tr>
				</table>
			</td>
			</tr>
		</table>
	</odin:groupBox>
	<odin:editgrid property="grid" width="784" height="300">
		<odin:gridDataModel>
			<odin:gridDataCol name="eac121" />
  			<odin:gridDataCol name="aae135" />
  			<odin:gridDataCol name="aac003" />
  			<odin:gridDataCol name="aac004" />
  			<odin:gridDataCol name="eac117" />
  			<odin:gridDataCol name="eac118" />
  			<odin:gridDataCol name="eac119" />
  			<odin:gridDataCol name="eac120" isLast="true"/>
		</odin:gridDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="序号" dataIndex="eac121" width="40"/>
  			<odin:gridColumn header="身份证号" dataIndex="aae135" width="160"/>
  			<odin:gridColumn header="姓名"  dataIndex="aac003" width="80"/>
  			<odin:gridColumn header="性别"  dataIndex="aac004" width="40"/>
  			<odin:gridColumn header="系"  dataIndex="eac117" width="80"/>
  			<odin:gridColumn header="年级"  dataIndex="eac118" width="80"/>
  			<odin:gridColumn header="班级"  dataIndex="eac119" width="80"/>
  			<odin:gridColumn header="班主任"  dataIndex="eac120" width="80" isLast="true"/>
		</odin:gridColumnModel>
		<odin:gridJsonData>
        	{data:[]}
     	</odin:gridJsonData>
	</odin:editgrid>

</odin:form>
</odin:base>
</body>
</html>

