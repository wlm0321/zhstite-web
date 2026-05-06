<%@ page language="java" contentType="text/html; charset=GBk"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ead001 = request.getParameter("ead001");
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBk">
<title>缴费明细</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="getDetailsStub.js"></script>
<script type="text/javascript" src="getEab025Stub.js"></script>
</head>
<body>
<odin:base>
<table>
<tr>
	<odin:textEdit property="total" label="应征总额"></odin:textEdit>
	<!-- <odin:textEdit property="eab025" label="其中挂帐金额"></odin:textEdit> -->
</tr>
</table>

<odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:editgrid property="ac43" title="缴费信息" width="700" height="370" autoFill="false">
<odin:gridJsonDataModel>
	<odin:gridDataCol name="aac003"/>
  	<odin:gridDataCol name="aae140"/>
  	<odin:gridDataCol name="ezd001"/>
  	<odin:gridDataCol name="aae002"/> 
  	<odin:gridDataCol name="aae003"/>   
  	<odin:gridDataCol name="aic020"/>
  	<odin:gridDataCol name="eac003"/>
 	<odin:gridDataCol name="aae020"/>
  	<odin:gridDataCol name="aae021"/>
  	<odin:gridDataCol name="aae022"/>
  	<odin:gridDataCol name="aae023"/>
    <odin:gridDataCol name="aae058" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  	<odin:gridRowNumColumn />
	<odin:gridColumn  header="姓名" dataIndex="aac003" width="50"></odin:gridColumn>
  	<odin:gridColumn  header="险种"  width="80" dataIndex="aae140" editor="select" codeType="AAE140" edited="false"/>
  	<odin:gridColumn  header="费款所属期" width="80" dataIndex="aae002" edited="false"/>
  	<odin:gridColumn  header="对应费款期" width="80" dataIndex="aae003" edited="false"/>
  	<odin:gridColumn  header="缴费基数" width="60"  dataIndex="aic020" edited="false"/>
  	<odin:gridColumn  header="单位应缴" width="60" dataIndex="aae020" edited="false" />
  	<odin:gridColumn  header="单位划账" width="60" dataIndex="aae021" edited="false" />
  	<odin:gridColumn  header="个人应缴" width="60" dataIndex="aae022" edited="false" />
  	<odin:gridColumn  header="个人划账" width="60" dataIndex="aae023" edited="false" />
    <odin:gridColumn  header="总金额" width="60" dataIndex="aae058" edited="false" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{data:[]}
</odin:gridJsonData>			
</odin:editgrid>
<script>
	Ext.onReady(function(){
		var ead001=<%=ead001%>;	
		getDetails(ead001,getSucc,null,true,true);
		// getEab025(ead001, getEab025Succ, null, true, true);
	});
	
	function getSucc(response){
		var total = 0;
		var ac43Store = Ext.getCmp('ac43').store;
		var ac43Data=new Array(response.data.length);
		for(var i=0; i<response.data.length; i++){
			ac43Data[i]=new Ext.data.Record({});
			ac43Data[i].data.aac003=response.data[i].aac003;
			ac43Data[i].data.aae002=response.data[i].aae002;
			ac43Data[i].data.aae003=response.data[i].aae003;
			ac43Data[i].data.aae140=response.data[i].aae140;
			ac43Data[i].data.aic020=response.data[i].aic020;
			ac43Data[i].data.aae022=response.data[i].aae022;
			ac43Data[i].data.aae023=response.data[i].aae023;
			ac43Data[i].data.aae020=response.data[i].aae020;
			ac43Data[i].data.aae021=response.data[i].aae021;
			ac43Data[i].data.aae058=response.data[i].aae058;
			total = total + response.data[i].aae058;
		}
		ac43Store.removeAll();
  		ac43Store.add(ac43Data);
  		document.all.total.value = Math.round(total*100)/100;
	}
	
	function getEab025Succ(response){
		document.all.eab025.value = response.data
	}
</script>
</odin:base>
</body>
</html>

