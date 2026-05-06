<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>人员批量导入</title>
<%
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%>
<odin:head></odin:head>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="InterfaceDataImport.js"></script>
<script type="text/javascript" src="checkAccountInfoIsRightStub.js"></script>

<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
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
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar isLast="true"  text="保存" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
	<odin:groupBox title="银行导入信息">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		
			<tr>
			<td colspan="6">
				<table>
					<tr>
						<td>
							<input type="file" id="upfile" name="upfile" size="70" onchange="excuteBank()"/>
						</td>
						<td>
							注：excel内容要求设置为文本格式，尤其是时间 格式：2014-01-01
						</td>
					</tr>
				</table>
			</td>
			</tr>
		</table>
	</odin:groupBox>
		<odin:groupBox title="住房导入信息">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		
			<tr>
			<td colspan="6">
				<table>
					<tr>
						<td>
							<input type="file" id="upfile2" name="upfile2" size="70" onchange="excuteHousing()"/>
						</td>
					</tr>
				</table>
			</td>
			</tr>
		</table>
	</odin:groupBox>
		<odin:groupBox title="车管导入信息">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		
			<tr>
			<td colspan="6">
				<table>
					<tr>
						<td>
							<input type="file" id="upfile3" name="upfile3" size="70" onchange="excuteCar()"/>
						</td>
					</tr>
				</table>
			</td>
			</tr>
		</table>
	</odin:groupBox>
		<odin:groupBox title="地税导入信息">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
		
			<tr>
			<td colspan="6">
				<table>
					<tr>
						<td>
							<input type="file" id="upfile4" name="upfile4" size="70" onchange="excuteLandTax()"/>
						</td>
					</tr>
				</table>
			</td>
			</tr>
		</table>
	</odin:groupBox>
	<odin:form action="/com/insigma/siis/local/module/civilcheckmgmt/InterfaceData/SaveAction?method=save" method="post">
	<odin:hidden property="saveData"/>	 
	<odin:hidden property="addTime" />
	<odin:gridSelectColJs name="hkc199" codeType="HKC199"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="hkc142" codeType="HKC142"></odin:gridSelectColJs>
	<odin:editgrid property="grid" width="784" height="300">
		<odin:gridDataModel>
		<odin:gridDataCol name="eab009"/>
		<odin:gridDataCol name="eab030"/>
		<odin:gridDataCol name="aac003s"/>
		<odin:gridDataCol name="aae135s"/>
		<odin:gridDataCol name="aac003"/>
		<odin:gridDataCol name="aae135"/>
		<odin:gridDataCol name="date"/>
		<odin:gridDataCol name="hkc142"/>
		<odin:gridDataCol name="aac001"/>
		<odin:gridDataCol name="hkc001"/>
		<odin:gridDataCol name="hkc199"/>
		<odin:gridDataCol name="hkc201"/>
		<odin:gridDataCol name="hkc202"/>
		<odin:gridDataCol name="hkc203"/>
		<odin:gridDataCol name="hkc204"/>
		<odin:gridDataCol name="hkc205"/>
		<odin:gridDataCol name="hkc206"/>
		<odin:gridDataCol name="hkc207"/>
		<odin:gridDataCol name="hkc208"/>
		<odin:gridDataCol name="hkc209"/>
		<odin:gridDataCol name="hkc210"/>
		<odin:gridDataCol name="hkc211"/>
		<odin:gridDataCol name="hkc212"/>
		<odin:gridDataCol name="hkc213"/>
		<odin:gridDataCol name="hkc214"/>
		<odin:gridDataCol name="hkc215"/>
		<odin:gridDataCol name="hkc216"/>
		<odin:gridDataCol name="hkc217"isLast="true"/>

		</odin:gridDataModel>
		<odin:gridColumnModel>
			<odin:gridRowNumColumn />
			<odin:gridColumn header="镇/街道"  dataIndex="eab009" width="60" />
  			<odin:gridColumn header="村/社区"  dataIndex="eab030" width="60"/>
  			<odin:gridColumn header="户主" dataIndex="aac003s" width="60"/>
  			<odin:gridColumn header="户主身份证" dataIndex="aae135s" width="100"/>
  			<odin:gridColumn header="姓名" dataIndex="aac003" width="60" />
  			<odin:gridColumn header="身份证" dataIndex="aae135" width="100"/>
  			<odin:gridColumn header="分流时间" dataIndex="date" width="100"/>
  			<odin:gridColumn  header="核对申请类型"     dataIndex="hkc142" hidden="false" edited="false" width="90" codeType="HKC142" editor="select"/>
  			<odin:gridColumn header="人员编号" dataIndex="aac001" hidden="true" />
  			<odin:gridColumn header="申请编号" dataIndex="hkc001" hidden="true"/>
  			<odin:gridColumn header="接口类型" dataIndex="hkc199" editor="select"/>
  			<odin:gridColumn header="内容1" dataIndex="hkc201" hidden="true"/>
			<odin:gridColumn header="内容2" dataIndex="hkc202" hidden="true"/>
			<odin:gridColumn header="内容3" dataIndex="hkc203" hidden="true"/>
			<odin:gridColumn header="内容4" dataIndex="hkc204" hidden="true"/>
			<odin:gridColumn header="内容5" dataIndex="hkc205" hidden="true"/>
			<odin:gridColumn header="内容6" dataIndex="hkc206" hidden="true"/>
			<odin:gridColumn header="内容7" dataIndex="hkc207" hidden="true"/>
			<odin:gridColumn header="内容8" dataIndex="hkc208" hidden="true"/>
			<odin:gridColumn header="内容9" dataIndex="hkc209" hidden="true"/>
			<odin:gridColumn header="内容10" dataIndex="hkc210" hidden="true"/>
			<odin:gridColumn header="内容11" dataIndex="hkc211" hidden="true"/>
			<odin:gridColumn header="内容12" dataIndex="hkc212" hidden="true"/>
			<odin:gridColumn header="内容13" dataIndex="hkc213" hidden="true"/>
			<odin:gridColumn header="内容14" dataIndex="hkc214" hidden="true"/>
			<odin:gridColumn header="内容15" dataIndex="hkc215" hidden="true"/>
			<odin:gridColumn header="内容16" dataIndex="hkc216" hidden="true"/>
			<odin:gridColumn header="内容17" dataIndex="hkc217" hidden="true" isLast="true" />

		</odin:gridColumnModel>
		<odin:gridJsonData>
        	{data:[]}
     	</odin:gridJsonData>
	</odin:editgrid>
	<%-- 
	<odin:editgrid property="grid_error" title="错误数据" width="784" height="300">
		<odin:gridDataModel>
  		<odin:gridDataCol name="eab009"/>
		<odin:gridDataCol name="eab030"/>
		<odin:gridDataCol name="aac003s"/>
		<odin:gridDataCol name="aae135s"/>
		<odin:gridDataCol name="aac003"/>
		<odin:gridDataCol name="aae135"/>
		<odin:gridDataCol name="aac001"/>
		<odin:gridDataCol name="hkc001"/>
		<odin:gridDataCol name="hkc199"/>
		<odin:gridDataCol name="hkc201"/>
		<odin:gridDataCol name="hkc202"/>
		<odin:gridDataCol name="hkc203"/>
		<odin:gridDataCol name="hkc204"/>
		<odin:gridDataCol name="hkc205"/>
		<odin:gridDataCol name="hkc206"/>
		<odin:gridDataCol name="hkc207"/>
		<odin:gridDataCol name="hkc208"/>
		<odin:gridDataCol name="hkc209"/>
		<odin:gridDataCol name="hkc210"/>
		<odin:gridDataCol name="hkc211"/>
		<odin:gridDataCol name="hkc212"/>
		<odin:gridDataCol name="hkc213"/>
		<odin:gridDataCol name="hkc214"/>
		<odin:gridDataCol name="hkc215"/>
		<odin:gridDataCol name="hkc216"/>
		<odin:gridDataCol name="hkc217"/>
  		<odin:gridDataCol name="errorMessage" isLast="true"/> 
		</odin:gridDataModel>

		<odin:gridColumnModel>
			<odin:gridColumn header="镇/街道"  dataIndex="eab009" />
  			<odin:gridColumn header="村/社区"  dataIndex="eab030" />
  			<odin:gridColumn header="户主" dataIndex="aac003s" />
  			<odin:gridColumn header="户主身份证" dataIndex="aae135s" />
  			<odin:gridColumn header="姓名" dataIndex="aac003" />
  			<odin:gridColumn header="身份证" dataIndex="arc107" />
  			<odin:gridColumn header="人员编号" dataIndex="aac001" hidden="true" />
  			<odin:gridColumn header="申请编号" dataIndex="hkc001" hidden="true"/>
  			<odin:gridColumn header="接口类型" dataIndex="hkc199" editor="select"/>
  			<odin:gridColumn header="内容1" dataIndex="hkc201" hidden="true"/>
			<odin:gridColumn header="内容2" dataIndex="hkc202" hidden="true"/>
			<odin:gridColumn header="内容3" dataIndex="hkc203" hidden="true"/>
			<odin:gridColumn header="内容4" dataIndex="hkc204" hidden="true"/>
			<odin:gridColumn header="内容5" dataIndex="hkc205" hidden="true"/>
			<odin:gridColumn header="内容6" dataIndex="hkc206" hidden="true"/>
			<odin:gridColumn header="内容7" dataIndex="hkc207" hidden="true"/>
			<odin:gridColumn header="内容8" dataIndex="hkc208" hidden="true"/>
			<odin:gridColumn header="内容9" dataIndex="hkc209" hidden="true"/>
			<odin:gridColumn header="内容10" dataIndex="hkc210" hidden="true"/>
			<odin:gridColumn header="内容11" dataIndex="hkc211" hidden="true"/>
			<odin:gridColumn header="内容12" dataIndex="hkc212" hidden="true"/>
			<odin:gridColumn header="内容13" dataIndex="hkc213" hidden="true"/>
			<odin:gridColumn header="内容14" dataIndex="hkc214" hidden="true"/>
			<odin:gridColumn header="内容15" dataIndex="hkc215" hidden="true"/>
			<odin:gridColumn header="内容16" dataIndex="hkc216" hidden="true"/>
			<odin:gridColumn header="内容17" dataIndex="hkc217" hidden="true"/>
  			<odin:gridColumn  header="错误信息" dataIndex="errorMessage" width="200" isLast="true" />
		</odin:gridColumnModel>
		<odin:gridJsonData>
        	{data:[]}
     	</odin:gridJsonData>
	</odin:editgrid> --%>
	</odin:form>
</odin:base>
</body>
</html>
<tags:SysCalControl/>
<tags:SysParam />

