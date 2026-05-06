<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>


<html>
<head>
<title>财务凭证信息预览</title>
<script type="text/javascript" src="browse.js"></script>
<script type="text/javascript" src="BrowseFinanceCertificateStub.js"></script>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
</head>
<body>
<%
	String ead028 = request.getParameter("ead028_s");
	String ead005 = request.getParameter("ead005");
	String aaa121 = request.getParameter("aaa121");
	String ead040 = request.getParameter("ead040");
%>
	 <odin:base>
		 <div id="div_grid3"></div>
		 <odin:hidden property="ead028" value="<%=ead028%>"/>  
		 <odin:gridSelectColJs name="ead011" codeType="EAD011" ></odin:gridSelectColJs>
		 <odin:editgrid autoFill="true" forceNoScroll="false"
						property="browselist"  title="财务凭证信息" width="1200"
						height="430" applyTo="div_grid3"  >
			<odin:gridJsonDataModel id="id" root="data"
				totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="ead142" />
				<odin:gridDataCol name="ead004" />
				<odin:gridDataCol name="ead143" type="float" />
				<odin:gridDataCol name="ead144" type="float" />
				<odin:gridDataCol name="eaz052"/>
				<odin:gridDataCol name="ead131" type="date"/>
				<odin:gridDataCol name="ead145"    />
				<odin:gridDataCol name="ead146" />
				<odin:gridDataCol name="ead147" />
				<odin:gridDataCol name="ead148"/>
				<odin:gridDataCol name="ead011" />
				<odin:gridDataCol name="ead030"  isLast="true"/>	
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn  header="摘要" align="left"
					width="100" dataIndex="ead142"  renderer="renderDigest"/>
				<odin:gridColumn header="记账科目编码" align="right" width="40" dataIndex="ead004"  />
				<odin:gridColumn header="借方金额" align="right" width="40"  dataIndex="ead143" />
				<odin:gridColumn header="贷方金额" align="right" width="40" required="true" dataIndex="ead144" />
				<odin:gridColumn header="支票号码" width="40" align="right"  dataIndex="eaz052"  />
				<odin:gridColumn header="收支日期" width="40"  align="center" dataIndex="ead131"  />
				<odin:gridColumn header="项目核算编码" align="right" width="40" dataIndex="ead145"/>
				<odin:gridColumn header="部门核算编码" align="right" width="40"  dataIndex="ead146"  />
				<odin:gridColumn header="供应商编码" align="right" width="40"  dataIndex="ead147"  />
				<odin:gridColumn header="客户编码" align="right" width="40"  dataIndex="ead148"  />
				<odin:gridColumn header="借贷方向"align="left"  editor="select" edited="false" codeType="EAD011"
					width="50"  dataIndex="ead011"  hidden="true"/>
				<odin:gridColumn header="凭证流水号" align="right" width="50" dataIndex="ead030"
					 hidden="true" isLast="true" />
			</odin:gridColumnModel>
			<odin:gridJsonData>
 			{
        		data:[]   
 			} 
			</odin:gridJsonData>
		</odin:editgrid>
		<div id="test3">
			<table>
				<tr>
					<odin:numberEdit property="times" colspan="2" decimalPrecision="2" label="贷方总额:" value="0.00" readonly="true" size="25" />
					<td width="100"></td>
					<odin:numberEdit property="sum" colspan="2" decimalPrecision="2" label="借方总额:" value="0.00" readonly="true" size="25" />
				</tr>
			</table>
		</div>
		
		<br>
		<table width="100%">
			<tr><td align="center">
				<table>
		   			<tr>
		    		<td width="60"><odin:button text="确定" handler="sure"/></td>
		    		<td width="60"><odin:button text="取消" handler="cancel"/></td>
		  			</tr>
		  		</table>
		  	</td></tr>
		</table> 	
	</odin:base>

	<script type="text/javascript">
		 var ead028 = document.all.ead028.value;
		 var aaa121=<%=aaa121%>;
		 var ead005=<%=ead005%>;
		 var ead040=<%=ead040%>;
		 BrowseFinanceCertificate(ead028,ead005,aaa121,ead040,BrowseFinanceCertificateSuccess,null);
	</script>

</body>
</html>

