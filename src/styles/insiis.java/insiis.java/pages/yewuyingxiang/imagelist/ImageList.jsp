<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>业务影像列表</title>
<odin:head/>

<script type="text/javascript" src="ImageList.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/basejs/imagebaseimageList.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/civilcheckmgmt/applyinfoaudit/getImanListStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/civilcheckmgmt/applyinfoaudit/getImanList1Stub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/civilcheckmgmt/applyinfoaudit/getImanAcceptNoStub.js"></script>

<OBJECT ID="TestMfcAtl_Control" codeBase="ImScan.CAB#version=1,0,0,0"  WIDTH="222" HEIGHT="222" classid="CLSID:6BF30F04-9F4A-4A4D-9477-987FF285B75D">
    <PARAM NAME="_Version" VALUE="65536">
    <PARAM NAME="_ExtentX" VALUE="12806">
    <PARAM NAME="_ExtentY" VALUE="1747">
    <PARAM NAME="_StockProps" VALUE="0">
</OBJECT>

<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>

<table width="98%" align="center" >      
<tr>
	<td>
	<odin:gridSelectColJs name="eaz421" codeType="aaa121" ></odin:gridSelectColJs> 
			<odin:editgrid property="grid1"  title="业务影像受理信息"  width="550" height="300"  autoFill="true"  sm="row"  rowDbClick="doDbClick">
				<odin:gridJsonDataModel>
						<odin:gridDataCol name="check" />
						<odin:gridDataCol name="eaz280" />
						<odin:gridDataCol name="eaz281" />
						<odin:gridDataCol name="eaz421" />
						<odin:gridDataCol name="eaz348" />
						<odin:gridDataCol name="eaz347" />
						<odin:gridDataCol name="eaz340" />
						<odin:gridDataCol name="eaz290" isLast="true"/>
				</odin:gridJsonDataModel>
				<odin:gridColumnModel>
					<odin:gridColumn  header="selectall" gridName="grid1" dataIndex="check" editor="checkbox" edited="true" width="25" align="center"/>
	  					<odin:gridColumn  header="受理ID" dataIndex="eaz280" width="80"  hidden="true"  edited="false"/>
	  					<odin:gridColumn  header="受理编号" dataIndex="eaz281" width="90"  editor="text" edited="false"/>
	  					<odin:gridColumn  header="受理业务类型" dataIndex="eaz421" editor="select"  width="140"  edited="false" />
	  					<odin:gridColumn  header="影像文件路径" dataIndex="eaz348" editor="text"  width="120"  edited="false" />
	  					<odin:gridColumn  header="影像文件名" dataIndex="eaz347"  editor="text" width="120"  edited="false" />
	  					<odin:gridColumn  header="影像文件ID" dataIndex="eaz340"  editor="text" width="120"  edited="false" hidden="true"/>
	  					<odin:gridColumn  header="影像流水号" dataIndex="eaz290"  editor="number" hidden="true"  width="100"  edited="false" isLast="true" />
				</odin:gridColumnModel>
				<odin:gridJsonData>
				{   
			        data:[]
			    }
				</odin:gridJsonData>
			</odin:editgrid>
	</td>	   
</tr>	
<tr>
<odin:hidden property="opseno" />
<odin:hidden property="aaa121" />
<odin:hidden property="acceptno" />
<odin:hidden property="imanaddress"/>
</tr>
</table>
<table width="100%">
	<tr><td align="center">
		<table>
   			<tr>
   			<%String flag = request.getParameter("flag");
				if (flag.equals("1")) {%>
				<td width="60"><odin:button text="&nbsp;&nbsp;影像上传窗口&nbsp;&nbsp;" handler="openimage"/></td>
   				<td width="60"><odin:button text="&nbsp;&nbsp;新增&nbsp;&nbsp;" handler="add"/></td>
   				<td width="60"><odin:button text="&nbsp;&nbsp;删除&nbsp;&nbsp;" handler="del"/></td>
   			<%}%>
    			<td width="60"><odin:button text="&nbsp;&nbsp;影像预览窗口&nbsp;&nbsp;" handler="showimage"/></td>
  			</tr>
  		</table>
  	</td></tr>
</table> 

<script>
	Ext.onReady(function(){	
	 	var opseno = <%=request.getParameter("opseno")%>;
	 	document.all.opseno.value = opseno;
	 	var aaa121 = <%=request.getParameter("aaa121")%>;
	 	document.all.aaa121.value = aaa121;
	 	var acceptno = <%=request.getParameter("acceptno")%>;
	 	document.all.acceptno.value = acceptno;
	    getImanListByOpseno(opseno,aaa121);
	    getImanNo();
	});
	
</script>

</odin:base>
</body>
</html>

