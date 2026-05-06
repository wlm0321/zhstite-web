<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>定点医疗机构信息</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
</head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="medOrgMgmt_info.js"></script>
<script type="text/javascript" src="queryKf04Stub.js"></script>
<script type="text/javascript" src="getImeStub.js"></script>
<script type="text/javascript" src="getPersonTypeInfoStub.js"></script>
<body>
<odin:base>

<odin:form action="/com/insigma/siis/local/module/medicalmgmt/medorgmgmt/SaveAction.java?method=save"><br>
<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
<odin:tabLayOut />
   <tr><td>
	<odin:groupBox title="定点医疗机构信息">
	  <table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   		<tr>   
			 <odin:textEdit property="akb020" label="医疗机构编号" required="true" size="15"/>
			 <odin:textEdit property="aae044" label="医院名称" colspan="4" onchange="getIme1()" size="50" required="true"/>
			 <odin:select property="aka101" codeType="aka101" label="机构等级" size="12" required="true"/>	
		   </tr>
		   <tr>   
		     <odin:textEdit property="aka020" label="拼音助记码" size="15" disabled="true"/>
			 <odin:textEdit property="aka021" label="五笔助记码" size="15" disabled="true"/>
		     <odin:select property="akb022" codeType="akb022" label="机构类型" size="12" required="true" /> 
			 <odin:select property="akb023" codeType="akb023" label="机构类别" size="12" required="true" />
		   </tr>
		   <tr>   
		     <odin:dateEdit property="aae030" label="申请开始日期" size="12" required="true"/>
		     <odin:dateEdit property="aae031" label="结束日期"  size="12" />
		     <odin:select property="aaa162" codeType="aaa162" label="协议状态" required="true" size="12"/>
		      <odin:select property="JJLX" codeType="JJLX" label="经济类型" size="12" required="true" /> 
		   </tr>
		   <tr>  
			 <odin:textEdit property="aae005" label="联系电话" size="15" required="true"/> 
		     <odin:textEdit property="aae159" label="电子邮箱" size="15"/>	
			 <odin:textEdit property="aae007" label="邮政编码" size="15"/>	
		   </tr>
		   <tr>   
			 <odin:textEdit property="akf003" label="IP地址" required="true" size="15"/>
			 <odin:textEdit property="ekf010" label="分配服务器地址" colspan="5"  required="true" size="50"/>
		   </tr>
		   <tr>  
			 <odin:textEdit property="aae004" label="信息科联系人" size="15" required="true"/>
			 <odin:textEdit property="aae006" label="地址" colspan="5" required="true" size="50"/>
		   </tr>
		   <odin:hidden property="aaz107" />  
   	  </table>
    </odin:groupBox>
   </td></tr>
</table> 
<table align="center" width="50%">
	 <odin:gridSelectColJs name="eae020" codeType="EAE020"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aaa138" codeType="AAA138"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="ekf006" codeType="EKF006"></odin:gridSelectColJs>
	<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
	<odin:grid  autoFill="false" property="grid1" title="查询结果"  height="300">
	<odin:gridDataModel >
	  <odin:gridDataCol name="check" />
	  <odin:gridDataCol name="eae020" />
	  <odin:gridDataCol name="aaa138" />
	  <odin:gridDataCol name="ekf006" />
	  <odin:gridDataCol name="aae100" isLast="true" />
	</odin:gridDataModel>
	<odin:gridColumnModel>
	  <odin:gridRowNumColumn />
	  <odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox"  edited="true"   />
	  <odin:gridColumn  header="医保小险种" dataIndex="eae020" editor="select"  codeType="EAE020" width="150"/>
	  <odin:gridColumn  header="人群分类" dataIndex="aaa138" editor="select"  codeType="AAA138"  width="120"/>
	    <odin:gridColumn  header="报销类型" dataIndex="ekf006" editor="select"  codeType="EKF006"  width="120"/>
	  <odin:gridColumn  header="开通标志" dataIndex="aae100"  editor="select"  codeType="AAE100"  isLast="true" width="100"/>
	</odin:gridColumnModel>	
	<odin:gridJsonData>
		{data:[]}
	</odin:gridJsonData>		
	</odin:grid>
	</table>
</odin:form> 

<script>
Ext.onReady(function(){
	//document.all.aae030.value = obj.aae030;
	odin.setSelectValue("aka101","1");
	//pageOnLoad();		
})
</script>
</odin:base>
</body>
</html>

