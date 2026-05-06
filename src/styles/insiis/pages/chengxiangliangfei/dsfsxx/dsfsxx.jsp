<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
      
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>

        
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="dsfsxx.js"></script>
<script type="text/javascript" src="bfsjStub.js"></script>
<script type="text/javascript" src="getInfo2Stub.js"></script>
</head> 
<body>  
<odin:base>
<tags:BasicExcelReadAndExp/> 
<tags:ShortcutKey/>
<form name="clearForm">

 	<tags:BasicEmpInfo onPersonSelected="setInfo" onPersonCleared=""/> 		
   <odin:groupBox title="人员补发">
   <table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
			<tr>
				<odin:textEdit property="aac001fu" label="系统人员ID" onchange="getInfo1()"></odin:textEdit>
				<odin:textEdit property="aac001" label="人员编码" onchange="getInfo()"></odin:textEdit>
			</tr>
		<tr>
			<odin:textEdit property="aac003" label="姓名" readonly="true"></odin:textEdit>
			<odin:textEdit property="aae135" label="身份证号" required="true" readonly="true"></odin:textEdit>
			<odin:textEdit property="eac001" label="社会保障号" readonly="true"></odin:textEdit>
		</tr>
		<tr>
			<odin:select property="dsf001" label="补发类型" required="true"  onchange="setkind" codeType="DSF001"></odin:select>
			<odin:select property="aae140" label="补发险种" required="true"  codeType="AAE140" filter=" aaa102 in('12','25')"  ></odin:select>
			<td><odin:button handler="tj" text="提交"></odin:button> </td>
		</tr>
	</table>
	</odin:groupBox>
</form>  
</odin:base>
</body>
</html>

