<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
</head>
<body>
<odin:base>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>
<table width="98%" align="center">
<tr><td>
<odin:groupBox title="请输入查询条件">
<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <tr>
     <odin:textEdit property="SEKA034" label="项目内码" size="12"/>   
	 <odin:textEdit property="SAKA060" label="项目编码" size="12"/>
	 <odin:textEdit property="SAKA066" label="拼音简码" size="12"/>	
	 <odin:textEdit property="SEKA006" label="五笔简码" size="12"/>
   </tr>
   <tr>  
     <odin:textEdit property="SAKA069" label="自付比例" size="12"/>
	 <odin:textEdit property="SAKA0681" label="价格范围" size="12"/>	 
     <odin:textEdit property="SAKA061" label="项目名称" size="50" colspan="6"/>   
	 
   </tr>
</table>
</odin:groupBox> 
<odin:groupBox title="诊疗项目维护">
<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
   <tr>   
	 <odin:textEdit property="AKA060" label="项目编码" size="12"/>
	 <odin:textEdit property="AKA066" label="拼音简码" size="12"/>
	 <odin:textEdit property="AKA061" label="项目名称" size="40" colspan="4"/>	 
   </tr>
   <tr>   
   	 <odin:textEdit property="EKA006" label="五笔简码" size="12"/>
	 <odin:textEdit property="AAE030" label="开始时间" size="12"/>
	 <odin:textEdit property="AAE031" label="结束时间" size="12"/>
	 <odin:textEdit property="AKA063" label="收费类别" size="12" />
   </tr>
   <tr>   
	 <odin:textEdit property="AKA067" label="计价单位" size="12"/>
	 <odin:textEdit property="AKA068" label="标准价格" size="12"/>
	 <odin:textEdit property="EKE002" label="住院限额" size="12"/>	
	 <odin:textEdit property="EKE003" label="门诊限额" size="12"/>
   </tr>
   <tr>   
	 <odin:numberEdit property="AKA069" label="自付比例" size="12"/>
	 <odin:textEdit property="EKA025" label="离休比例" size="12"/>
	 <odin:textEdit property="EKA026" label="二乙比例" size="12"/>	
	 <odin:textEdit property="eka040" label="工伤比例" size="12"/>
   </tr>
   <tr>
   <odin:select property="EKE001" editor="true" label="使用范围" size="9" data="['1', '身份证'],['2', '毕业证'],['3', '军官正'],['4', '其他证件']"/> 
   <odin:select property="AKA065" editor="true" label="收费等级" size="9" data="['1', '身份证'],['2', '毕业证'],['3', '军官正'],['4', '其他证件']"/>
   <odin:select property="AAE100" editor="true" label="有效标志" size="9" data="['1', '身份证'],['2', '毕业证'],['3', '军官正'],['4', '其他证件']"/>
   <odin:select property="AKA101" editor="true" label="医院等级" size="9" data="['1', '身份证'],['2', '毕业证'],['3', '军官正'],['4', '其他证件']"/>
   </tr>
   <tr>
   <odin:textarea property="aae013" label="备注说明" value=""
	colspan="10" cols="120" rows="2">
    </odin:textarea>
   </tr>
</table>
</odin:groupBox> 
</td>
</tr>
</table>

<odin:gridWithPagingTool url="/samples/test/pageJsonData.jsp" property="grid5" pageSize="15" title="查询结果" width="750" height="400">
<odin:gridJsonDataModel  id="id" root="data" totalProperty="totalCount">
  <odin:gridDataCol name="AAE030" />
  <odin:gridDataCol name="AAE031" />
  <odin:gridDataCol name="EKA034" />
  <odin:gridDataCol name="AKA060" />
  <odin:gridDataCol name="AKA061" />
  <odin:gridDataCol name="AKA069" type="float"/>
  <odin:gridDataCol name="AKA063" />
  <odin:gridDataCol name="AKA101" />
  <odin:gridDataCol name="aka067" />
  <odin:gridDataCol name="aka068" type="float"/>
  <odin:gridDataCol name="EKA025" type="float"/>
  <odin:gridDataCol name="EKA026" type="float"/>
  <odin:gridDataCol name="eka040" type="float"/>
  <odin:gridDataCol name="EKE002" type="float"/>
  <odin:gridDataCol name="EKE003" type="float"/>
  <odin:gridDataCol name="AKA065" />
  <odin:gridDataCol name="AKA066" />
  <odin:gridDataCol name="EKA006" />
  <odin:gridDataCol name="AAE100" />
  <odin:gridDataCol name="aae013" />
  <odin:gridDataCol name="aae011" />		
  <odin:gridDataCol name="ead026" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn  header="开始时间" dataIndex="AAE030" width="100"/>
  <odin:gridColumn  header="结束时间" dataIndex="AAE031" width="100"/>
  <odin:gridColumn  header="项目内码" dataIndex="EKA034" width="100"/>
  <odin:gridColumn  header="项目编码" dataIndex="AKA060" />
  <odin:gridColumn  header="项目名称" dataIndex="AKA061" />
  <odin:gridColumn  header="自付比例" dataIndex="AKA069" />
  <odin:gridColumn  header="收费类别" dataIndex="AKA063" />
  <odin:gridColumn  header="医院等级" dataIndex="AKA101" />
  <odin:gridColumn  header="单位" dataIndex="aka067" />
  <odin:gridColumn  header="标准价格" dataIndex="aka068" />
  <odin:gridColumn  header="离休自付比例" dataIndex="EKA025" />
  <odin:gridColumn  header="二乙自付比例" dataIndex="EKA026" />
  <odin:gridColumn  header="工伤自付比例" dataIndex="eka040" />
  <odin:gridColumn  header="住院限额" dataIndex="EKE002" />
  <odin:gridColumn  header="门诊限额" dataIndex="EKE003" />
  <odin:gridColumn  header="收费项目等级" dataIndex="AKA065"/>
  <odin:gridColumn  header="拼音简码" dataIndex="AKA066" />
  <odin:gridColumn  header="五笔助记码" dataIndex="EKA006" />
  <odin:gridColumn  header="有效标志" dataIndex="AAE100" />
  <odin:gridColumn  header="备注" dataIndex="aae013" />
  <odin:gridColumn  header="操作人" dataIndex="aae011" />
  <odin:gridColumn  header="修改时间" dataIndex="ead026" isLast="true" />
</odin:gridColumnModel>				
</odin:gridWithPagingTool>

<table border="0" id="myform" align="center" width="750"  cellpadding="0" cellspacing="0">
   <tr>
    <td width="400"><odin:button text="操作日志" handler ="doSave"/></td>
    <td></td>
    <td width="40"><odin:button text="打印" handler ="doSave" /></td>
    <td width="40"><odin:button text="查询" handler ="doSave" /></td>
    <td width="40"><odin:button text="新增" handler ="doSave" /></td>
    <td width="40"><odin:button text="比例调整" handler ="doSave" /></td>
    <td width="40"><odin:button text="其他修改" handler ="doSave" /></td>
    <td width="40"><odin:button text="清空条件" handler ="doSave" /></td>
    <td width="40"><odin:button text="关闭" handler ="doSave" /></td>
   </tr>
</table> 
</odin:base>
</body>
</html>

