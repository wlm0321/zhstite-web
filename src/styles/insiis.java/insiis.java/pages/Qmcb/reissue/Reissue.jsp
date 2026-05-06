<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
      
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<%	
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
%> 
        
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="Reissue.js"></script>
<script type="text/javascript" src="reissueStub.js"></script>
<script type="text/javascript" src="getInfo2Stub.js"></script>
</head> 
<body>  
<odin:base>
<tags:BasicExcelReadAndExp/> 
<tags:ShortcutKey/>
<form name="clearForm">
<odin:tab id="tab" width="100%" height="750" tabchange="beforeTabChange">
   <odin:tabModel>
       <odin:tabItem title="人员补发" id="tab1"></odin:tabItem>
       <odin:tabItem title="单位补发" id="tab2" isLast="true"></odin:tabItem>     
   </odin:tabModel>
 	<odin:tabCont itemIndex="tab1" className="tab1">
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
			<odin:select property="eaj001" label="补发类型" required="true" filter=" aaa102 in('6020','6030','6021','6120','6130','6031','6131','6040')" onchange="setkind" codeType="EAJ001"></odin:select>
			<odin:select property="kind" label="副选项" readonly="true" ></odin:select>
			<td><odin:button handler="tj" text="提交"></odin:button> </td>
		</tr>
	</table>
	</odin:groupBox>
	
	</odin:tabCont>
	<odin:tabCont itemIndex="tab2" className="">
	<odin:groupBox title="单位信息">
				<table width="101%" border="0" cellpadding="0" cellspacing="0">
					<odin:tabLayOut />
					<tr>
						<tags:BasicCorpInfoSimple selectSuccess="setInfo2" dispWidth="554" selectFailure="orgSearch" />
					</tr>
			    </table>		       
		    </odin:groupBox>
   <odin:groupBox title="单位补发">
   <table border="0" id="myform2" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <odin:tabLayOut />
		<tr>
			<odin:textEdit property="aab004a" label="名称" readonly="true"></odin:textEdit>
			<odin:textEdit property="aab001a" label="单位编号" readonly="true"></odin:textEdit>
			<odin:textEdit property="aaz001a" label="组织编号" readonly="true"></odin:textEdit>
		</tr>
		<tr>
			<odin:select property="eaj001a" label="补发类型" required="true" filter=" aaa102 in('6010','6011','6110','6111')" onchange="setkinda" codeType="EAJ001"></odin:select>
			<odin:select property="kinda" label="副选项" readonly="true" ></odin:select>
			<td><odin:button handler="tj2" text="提交"></odin:button> </td>
		</tr>
	</table>
	</odin:groupBox>
	
	</odin:tabCont>
		
	
</odin:tab> 
</form>  
</odin:base>
</body>
</html>

