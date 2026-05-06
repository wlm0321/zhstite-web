<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<%	
	response.setHeader("Pragma","No-cache") ;
	response.setHeader("Cache-Control","no-cache");
	response.setDateHeader("Expires", 0);
	response.setCharacterEncoding("GBK");
%>
   
<odin:head/>
<odin:MDParam></odin:MDParam> 
<script type="text/javascript" src="feishuiresult.js"></script>  
<script type="text/javascript" src="getDataDictionaryStub.js"></script> 
<script type="text/javascript">
	var aae011='<%=SysUtil.getCacheCurrentUser().getUser().getOperatorname()%>';
</script>
</head>
<body> 

<odin:base>

<tags:BasicExcelReadAndExp/>
<tags:ShortcutKey/>


	<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
	<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
		<odin:textForToolBar text="业务输入区"/>
		<odin:fill/>
		<odin:opLogButtonForToolBar/>
		<odin:buttonForToolBar text="查询"  handler="setValue" iconCls="iconToolBarBtnClearall"/>	
		<odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall" isLast="true"/>	
	</odin:toolBar>
	<table>
			<tr>
				<td height="26" >&nbsp;</td>
			</tr>
	</table>
	<tags:BasicEmpInfo onPersonSelected="select1" onPersonCleared=""/>
	
	  <odin:hidden property="aac001" />

	   <odin:groupBox title="查寻信息">
	   		<table>
	   			<tr>
	   				<odin:dateEdit property="aae002a" label="业务期(起)"></odin:dateEdit>
	   				<odin:dateEdit property="aae002b" label="业务期(终)"></odin:dateEdit>
	   			</tr>
	   		</table>
	   </odin:groupBox>
		<odin:gridWithPagingTool property="list1" title="查询结果"  isFirstLoadData="false" autoFill="false" forceNoScroll="false"  
			width="780" height="170" pageSize="5" url="/common/pageQueryAction.do?method=query">
			<odin:gridJsonDataModel root="data" totalProperty="totalCount">
			    <odin:gridDataCol name="nump"/>
			    <odin:gridDataCol name="ywdh"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="ezd003"/>
				<odin:gridDataCol name="ezd004"/>
	  			<odin:gridDataCol name="ezd007" isLast="true"/> 
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
			<odin:gridRowNumColumn />
				<odin:gridColumn  header="查询" width="60" dataIndex="nump" edited="false" renderer="opsenoToRollbackUrl" />
				<odin:gridColumn  header="业务单号" width="140" dataIndex="ywdh" />
	  			<odin:gridColumn  header="身份证" width="120" dataIndex="aae135"  edited="false"/>
	  			<odin:gridColumn  header="姓名" width="80" dataIndex="aac003"  edited="false"/>
	  			<odin:gridColumn  header="金额" width="100" dataIndex="ezd003"  edited="false"/>	
	 			<odin:gridColumn  header="最迟缴款期" width="100" dataIndex="ezd004" edited="false"/>
	 			<odin:gridColumn  header="到账标记" width="80" dataIndex="ezd007"  edited="false"  isLast="true"/>
			</odin:gridColumnModel>
			<odin:gridJsonData>
				{
					'totalCount':0,
			 		'data':[]	
				}
			</odin:gridJsonData>
		</odin:gridWithPagingTool> 
<odin:groupBox title="返回信息">
<table>
	<tr>
		<odin:textEdit property="Noticeno" label="缴款单号" readonly="true" />
		<odin:textEdit property="channelno" label="缴款单来源渠道编号" readonly="true" />
		<odin:textEdit property="originalnoticeno" label="业务单号" readonly="true" />
	</tr>
	<tr>
		<odin:textEdit property="checkcode" label="校验码" readonly="true" />
		<odin:textEdit property="paylistno" label="支付单号" readonly="true" />
		<odin:textEdit property="payno" label="支付流水号" readonly="true" />
	</tr>
	<tr>
		<odin:textEdit property="certificateno" label="缴款凭证号" readonly="true" />
		<odin:textEdit property="ywcode" label="业务码" readonly="true" />
		<odin:textEdit property="tradecode" label="代收机构编号" readonly="true" />
	</tr>
	<tr>
		<odin:textEdit property="tradename" label="代收机构名称" readonly="true" />
		<odin:textEdit property="waycode" label="支付方式编码" readonly="true" />
		<odin:textEdit property="wayname" label="支付方式名称" readonly="true" />
	</tr>
	<tr>
		<odin:textEdit property="tradeno" label="交易流水号" readonly="true" />
		<odin:textEdit property="tradedate" label="业务归属日期" readonly="true" />
		<odin:textEdit property="paymoney" label="缴款金额" readonly="true" />
	</tr>
	<tr>
		<odin:textEdit property="paydate" label="缴款日期" readonly="true" />
		<odin:textEdit property="paytime" label="缴款时间" readonly="true" />
	</tr>
</table>	
</odin:groupBox>
</odin:base>
<script >   
   Ext.onReady(function(){		
		var aac001='<%=request.getParameter("aac001")%>';
	    if(aac001!="null"&&aac001!=""){
			odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
			                   {'personId':""+aac001},
			                   intelligentSearch_setPersonDetails,
			                   null);
	    }	
	});
                 
</script>
</body>
</html>

