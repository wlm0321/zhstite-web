<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<title>财政发送</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="SendBankSb.js"></script>
<script type="text/javascript" src="querySendInfoStub.js"></script>

</head>
<body>
<% 
	com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
	String date = com.insigma.siis.local.util.DateUtil.dateToNormalString(com.insigma.siis.local.util.DateUtil.addDays(s.getSysdate(),0));
%>
<odin:base>
<div id="btnToolBarDiv" style="height:0"></div>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar  text="清屏" handler="clear" />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="查询"  handler="query"/>
	<odin:buttonForToolBar  text="发送银行" isLast="true"  handler="save"/>
</odin:toolBar>
<odin:form   action="/com/insigma/siis/local/module/financemgmt/sendbanksb/SaveAction.do?method=save" method="post">

<div id="test1">
 <odin:groupBox title="查询条件">
<table>
  	<tr>
  		<odin:dateEdit property="begin" label="开始时间" value="<%=date%>" format="Ymd" colspan="2"/>
  		<odin:dateEdit property="end" label="结束时间" value="<%=date%>" format="Ymd" colspan="2"/>
  		<odin:textEdit property="aaz030" label="应拨付计划ID"  ></odin:textEdit>
  		<odin:hidden property="ezd001s"/>
  	</tr>
  </table>
   </odin:groupBox> 
  
</div>

        <odin:gridSelectColJs name="aae008" codeType="AAE008"></odin:gridSelectColJs>
		<odin:editgrid  property="adf7list" title="银行成功回盘数据" width="784"  height="480" >
			<odin:gridJsonDataModel id="id" root="data"  totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="bsb001"/>
				<odin:gridDataCol name="aaz030"/>
				<odin:gridDataCol name="bac043"/>
				<odin:gridDataCol name="money"  isLast="true"/>	
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="selectall" gridName="adf7list"  width="10" dataIndex="check" edited="true" editor="checkbox"/>
				<odin:gridColumn header="批次号"  width="30" dataIndex="bsb001" />
				<odin:gridColumn header="应付计划ID" width="50" dataIndex="aaz030"  />
				<odin:gridColumn header="人数" width="50" dataIndex="bac043"  />
				<odin:gridColumn header="金额" width="30" dataIndex="money"  isLast="true"  />
			</odin:gridColumnModel>
			<odin:gridJsonData>
 			{
        		data:[]   
 			} 
			</odin:gridJsonData>
		</odin:editgrid>	
		</odin:form>
</odin:base>

</body>
</html>
<tags:SysCalControl/>

