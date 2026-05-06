<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<title>财务应付明细</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="SocializedPaymentDetail.js"></script>
<script type="text/javascript" src="getDisposablePaymentDetailStub.js"></script>

</head>
<body>
<%
	String ead001 = request.getParameter("ead001");
%>
<odin:base>
		<odin:hidden property="ead001" value="<%=ead001%>"/>
		<div id="div_grid2"></div>  
 		<odin:gridSelectColJs name="ead130" codeType="EAD130" ></odin:gridSelectColJs>
		<odin:gridSelectColJs name="ead167" codeType="EAD167"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="aaa007" codeType="AAA007"></odin:gridSelectColJs>
		<odin:editgrid autoFill="true" forceNoScroll="false" collapsed="false"
			property="ad12list"  title="财务应付明细" width="790" collapsible="false"
			height="600" applyTo="div_grid2"  >
			<odin:gridJsonDataModel id="id" root="data"
				totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="ead027" />
				<odin:gridDataCol name="ead001" />
				<odin:gridDataCol name="aaa157"  />
				<odin:gridDataCol name="aaa007"  />
				<odin:gridDataCol name="aad006"/>
				<odin:gridDataCol name="ead018" type="float" />
				<odin:gridDataCol name="ead130" />
				<odin:gridDataCol name="ead167"  isLast="true"  />
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn id="yes" header="财务应收应付基金款项明细ID" align="center"
					width="40" dataIndex="ead027" hidden="true" />
				<odin:gridColumn header="财务应征应付ID" hidden="true" width="40" dataIndex="ead001" align="center" />
				<odin:gridColumn header="基金款项代码" width="40" align="center"
					dataIndex="aaa157" hidden="true"/>
				<odin:gridColumn header="基金类别" width="45" required="true" editor="select" 
					edited="false" codeType="AAA007" align="center" dataIndex="aaa007" />
				<odin:gridColumn header="基金款项名称" width="140" required="true"
					dataIndex="aad006" align="center" />
				<odin:gridColumn header="基金金额" width="45" required="true" 
					dataIndex="ead018" align="center" />
				<odin:gridColumn header="收支标记" editor="select" 
					edited="false" codeType="EAD130"  width="30" align="center" dataIndex="ead130"  />
				<odin:gridColumn header="收支状态" width="30" dataIndex="ead167" editor="select" 
					edited="false" codeType="EAD167" align="center"  isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
 			{
        		data:[]   
 			} 
			</odin:gridJsonData>
		</odin:editgrid>	
</odin:base>
<script type="text/javascript">
var ead001 = document.all.ead001.value;
getDisposablePaymentDetail(ead001,getDisposablePaymentDetailSuccess,null);
</script>
</body>
</html>
<tags:SysCalControl/>

