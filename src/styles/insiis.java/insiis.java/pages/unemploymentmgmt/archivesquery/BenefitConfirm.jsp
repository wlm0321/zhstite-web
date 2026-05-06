<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String aac001 = request.getParameter("aac001");
%>
<script>
	var aac001=<%=aac001%>;
</script>
<script type="text/javascript" src="BenefitConfirm.js"></script>
<script type="text/javascript" src="retriveConfirmInfoStub.js"></script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>失业待遇核定</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:gridSelectColJs name="aae145" codeType="AAE145"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae008" codeType="AAE008"></odin:gridSelectColJs>
<odin:grid property="gridItem"  title="失业待遇核定信息" autoFill="false" width="750" height="430">
<odin:gridDataModel>
  <odin:gridDataCol name="aae002" />
  <odin:gridDataCol name="aab001" />
  <odin:gridDataCol name="ejc006" />
  <odin:gridDataCol name="ajc092" />
  <odin:gridDataCol name="ajc059" />
  <odin:gridDataCol name="ajc151" />
  <odin:gridDataCol name="ajc076" />
  <odin:gridDataCol name="ajc097" />
  <odin:gridDataCol name="eae007" />
  <odin:gridDataCol name="eae008" />
  <odin:gridDataCol name="aae145" /> 
  <odin:gridDataCol name="aae008" />
  <odin:gridDataCol name="aae010" />
  <odin:gridDataCol name="eac014" />
  <odin:gridDataCol name="eac015" />
  <odin:gridDataCol name="eac016" />
  <odin:gridDataCol name="aae005" />
  <odin:gridDataCol name="eac101" />
  <odin:gridDataCol name="aae006" />   
  <odin:gridDataCol name="aae013" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridColumn  header="业务期" dataIndex="aae002" width="100"/>
  <odin:gridColumn  header="单位编码" dataIndex="aab001" width="100"/>
  <odin:gridColumn  header="农民工缴费月数" dataIndex="ejc006" width="100"/>
  <odin:gridColumn  header="城镇工缴费月数" dataIndex="ajc092" width="100"/>
  <odin:gridColumn  header="上次剩余享受月数" dataIndex="ajc059" width="100"/>
  <odin:gridColumn  header="核定失业金" dataIndex="ajc151" width="100"/>
  <odin:gridColumn  header="核定医疗补助金" dataIndex="ajc076" width="100"/>
  <odin:gridColumn  header="核定享受月数" dataIndex="ajc097" width="100"/>
  <odin:gridColumn  header="待遇享受开始年月" dataIndex="eae007" width="100"/>
  <odin:gridColumn  header="待遇享受终止年月" dataIndex="eae008" width="100"/>
  <odin:gridColumn  header="支付方式" dataIndex="aae145" codeType="AAE145"editor="select" edited="false" width="100"/>
  <odin:gridColumn  header="银行行号" dataIndex="aae008" codeType="AAE008" editor="select" width="100"/>
  <odin:gridColumn  header="银行帐号" dataIndex="eac014" width="100"/>
  <odin:gridColumn  header="收款人姓名" dataIndex="aae010" width="100"/>
  <odin:gridColumn  header="收款人地址" dataIndex="eac015" width="100"/>
  <odin:gridColumn  header="收款人邮编" dataIndex="eac016" width="100"/>
  <odin:gridColumn  header="联系电话" dataIndex="aae005" width="100"/>
  <odin:gridColumn  header="手机" dataIndex="eac101" width="100"/>
  <odin:gridColumn  header="联系地址" dataIndex="aae006" width="150"/>
  <odin:gridColumn  header="备注" dataIndex="aae013" width="200" isLast="true"/>
</odin:gridColumnModel> 
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:grid>
<script>
	Ext.onReady(function(){
		retrieveItemsInfo();
	});
</script>
</odin:base>
</body>
</html>

