<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<title>财政发送</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<script type="text/javascript" src="YhSuccessImport.js"></script>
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
	<odin:buttonForToolBar  text="导出数据"  handler="expPersonInfo" />
	<odin:buttonForToolBar  text="数据导入" isLast="true"  handler="save"/>
</odin:toolBar>
<odin:form   action="/com/insigma/siis/local/module/financemgmt/yhsuccessimport/SaveAction.do?method=save" method="post">

<div id="test1">
 <odin:groupBox title="查询条件">
<table>
  	<tr>
  		<odin:select property="balanceproject"  label="指标项目代码" codeType="BALANCEPROJECT"/>
  		<odin:dateEdit property="begin" label="开始时间" value="<%=date%>" format="Ymd" colspan="2"/>
  		<odin:dateEdit property="end" label="结束时间" value="<%=date%>" format="Ymd" colspan="2"/>
  		<odin:hidden property="ezd001s"/>
  	</tr>
  	<tr>
  		<odin:textEdit property="aac003" label="姓名"  />
  		<odin:textEdit property="aae135" label="身份证"  />
  	</tr>
  	<tr>
  	   <odin:numberEdit property="count" label="总记录数" readonly="true"></odin:numberEdit>
  	   <odin:numberEdit property="sum" label="汇总金额" readonly="true"></odin:numberEdit>
  	</tr>
  </table>
   </odin:groupBox> 
  
</div>

        <odin:gridSelectColJs name="aae008" codeType="AAE008"></odin:gridSelectColJs>
        <odin:gridSelectColJs name="balanceproject" codeType="BALANCEPROJECT"></odin:gridSelectColJs>
		<odin:editgrid  property="adf7list" title="银行成功回盘数据"  width="784" height="480" >
			<odin:gridJsonDataModel id="id" root="data"  totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="ead001"/>
				<odin:gridDataCol name="ezd001"/>
				<odin:gridDataCol name="dealdate"/>
				<odin:gridDataCol name="balanceproject"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="vouno"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="aae008"/>
				<odin:gridDataCol name="aae010"/>
				<odin:gridDataCol name="aae009"/>
				<odin:gridDataCol name="remark"/>
				<odin:gridDataCol name="money"  isLast="true"/>	
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="selectall" gridName="adf7list"  width="10" dataIndex="check" edited="true" checkBoxClick="checkBoxClick" checkBoxSelectAllClick="checkBoxClick"  editor="checkbox"/>
				<odin:gridColumn header="财务ID"  width="30" hidden="true" dataIndex="ead001" />
				<odin:gridColumn header="财政应付ID"  width="30" hidden="true" dataIndex="ezd001" />
				<odin:gridColumn header="指标名称" width="40" dataIndex="balanceproject" editor="select" codeType="balanceproject" />
				<odin:gridColumn header="银行入账日期" width="40" dataIndex="dealdate"  />
				<odin:gridColumn header="姓名" width="30" dataIndex="aac003"  />
				<odin:gridColumn header="身份证" width="80" dataIndex="aae135"  />
				<odin:gridColumn header="收款人户名" width="50" dataIndex="aae009"  />
				<odin:gridColumn header="收款人账户" width="100" dataIndex="aae010"  />
				<odin:gridColumn header="收款人开户行" width="40" dataIndex="aae008" editor="select" codeType="aae008" />
				<odin:gridColumn header="财政凭证号" width="60" dataIndex="vouno"  />
				<odin:gridColumn header="摘要信息" width="50" dataIndex="remark"  />
				<odin:gridColumn header="金额" width="60" dataIndex="money"  isLast="true"  />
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

