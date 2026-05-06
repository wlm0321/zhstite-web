<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<title>财政发送</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>
<script type="text/javascript" src="YhfailurePayment.js"></script>
<script type="text/javascript" src="querySendInfoStub.js"></script>
<script type="text/javascript" src="updateAcdhStub.js"></script>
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
	<odin:buttonForToolBar  text="修改"  handler="update"/>
	<odin:buttonForToolBar  text="发送银行数据生成" isLast="true"  handler="save"/>
</odin:toolBar>
<odin:form   action="/com/insigma/siis/local/module/financemgmt/yhfailurepayment/SaveAction.do?method=save" method="post">
                     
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
  	   	<odin:textEdit property="count" label="条数"  />
  		<odin:textEdit property="money" label="金额"  />
  	</tr>
  	<tr>
  		<odin:textEdit property="aac003" label="姓名"  />
  		<odin:textEdit property="aae135" label="身份证"  />
  		
  	</tr>
  </table>
   </odin:groupBox> 
   
  <odin:groupBox title="修改信息">
  <table>
  	<tr>
  		<odin:select property="aae008"  label="开户银行" codeType="AAE008"/>
  		<odin:textEdit property="aae009" label="开户名"/>
  		<odin:textEdit property="aae010" label="银行账号"/>
  		<odin:hidden property="ead001"/>
  	</tr>
  </table>
  </odin:groupBox>
  
</div>

        <odin:gridSelectColJs name="aae008" codeType="AAE008"></odin:gridSelectColJs>
		<odin:editgrid  property="adf7list" title="集中支付失败数据" width="784"  rowDbClick="doDbClick" height="480" >
			<odin:gridJsonDataModel id="id" root="data"  totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="ead001"/>
				<odin:gridDataCol name="ezd001"/>
				<odin:gridDataCol name="balanceproject"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="aae008"/>
				<odin:gridDataCol name="aae010"/>
				<odin:gridDataCol name="aae009"/>
				<odin:gridDataCol name="money"  isLast="true"/>	
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="selectall" gridName="adf7list"  width="10" dataIndex="check" edited="true" editor="checkbox"/>
				<odin:gridColumn header="财务ID"  width="30" hidden="true" dataIndex="ead001" />
				<odin:gridColumn header="财政应付ID"  width="30" hidden="true" dataIndex="ezd001" />
				<odin:gridColumn header="指标项目代码" width="50" dataIndex="balanceproject"  />
				<odin:gridColumn header="姓名" width="50" dataIndex="aac003"  />
				<odin:gridColumn header="身份证" width="80" dataIndex="aae135"  />
				<odin:gridColumn header="收款人户名" width="50" dataIndex="aae009"  />
				<odin:gridColumn header="收款人账户" width="100" dataIndex="aae010"  />
				<odin:gridColumn header="收款人开户行" width="40" dataIndex="aae008" editor="select" codeType="aae008" />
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

