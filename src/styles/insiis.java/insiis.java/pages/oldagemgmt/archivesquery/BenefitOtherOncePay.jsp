<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String aac001 = request.getParameter("aac001");
%>
<script>
	var aac001=<%=aac001%>;
</script>
<script type="text/javascript" src="BenefitOtherOncePay.js"></script>
<script type="text/javascript" src="BenefitOtherOncePayStub.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>其他支付查询</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>


<odin:grid property="gridItem"  title="其他支付查询" width="770" height="430">
<odin:gridDataModel>
  <odin:gridDataCol name="aae002" />
  <odin:gridDataCol name="aae042" />
  <odin:gridDataCol name="eic023" />
  <odin:gridDataCol name="eac046" />
  <odin:gridDataCol name="aae013" /> 
  <odin:gridDataCol name="aae145" />  
  <odin:gridDataCol name="eae021" />
  <odin:gridDataCol name="aae133" />  
  <odin:gridDataCol name="aae136" /> 
   <odin:gridDataCol name="aae011" />  
    <odin:gridDataCol name="aae036" isLast="true"/>   
  
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="业务期" dataIndex="aae002" width="50"/>
  <odin:gridColumn  header="支付年月" dataIndex="aae042" width="100" />
  <odin:gridColumn  header="支付类型" dataIndex="eic023"  width="100" />
  <odin:gridColumn  header="支付金额" dataIndex="eac046" width="100"/>
  <odin:gridColumn  header="备注" dataIndex="aae013" width="100"/>
  <odin:gridColumn  header="支付方式" dataIndex="aae145" width="100"/>
  <odin:gridColumn  header="领取人与参保人关系" dataIndex="eae021" width="100"/>
  <odin:gridColumn  header="领取人姓名" dataIndex="aae133" width="100"/>
  <odin:gridColumn  header="领取人证件号码" dataIndex="aae136" width="150" />
  <odin:gridColumn  header="经办人" dataIndex="aae011" width="150" />
  <odin:gridColumn  header="经办时间" dataIndex="aae036" width="150" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:grid>
<script>
	Ext.onReady(function(){
		
		BenefitOtherOncePay1(<%=aac001%>);
	});
</script>
</odin:base>
</body>
</html>

