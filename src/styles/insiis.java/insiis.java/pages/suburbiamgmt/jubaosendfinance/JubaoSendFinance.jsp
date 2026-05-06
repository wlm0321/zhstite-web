<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>



<html>
<head>
<title>居保财政发送</title>
<odin:head/>
<odin:MDParam>
</odin:MDParam>


<script type="text/javascript" src="JubaoSendFinance.js"></script>
<script type="text/javascript" src="querySendInfoStub.js"></script>

</head>
<body>
<% 
	com.insigma.siis.local.util.SysCal s = new com.insigma.siis.local.util.SysCal();
	String date = com.insigma.siis.local.util.DateUtil.dateToNormalString(s.getSysdate());
%>
<odin:base>

 
  

<div id="btnToolBarDiv" style="height:0"> </div>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:textForToolBar text="业务输入区"/>
	<odin:fill/>
	<odin:buttonForToolBar  text="清屏" handler="clear" />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="查询"  handler="querySendData" />
	<odin:buttonForToolBar isLast="true" text="发送财政" handler="save"  />
</odin:toolBar>




<odin:form   action="/com/insigma/siis/local/module/suburbiamgmt/jubaosendfinance/SaveAction.do?method=save" method="post">
<div id="test1">

<tags:BasicEmpInfo onPersonSelected="doSelect" onPersonCleared="doReset"/>

	
	<odin:groupBox title="单位">
		<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
	
			<tr>
				<odin:select property="ezd005" codeType="CZJDBM" label="乡镇街道"></odin:select>
				
				<tags:BasicCorpInfoSimple selectSuccess="orgSucc" selectFailure="orgSearch"/>
			</tr>
			<tr>
        		<odin:dateEdit property="begin" label="经办开始时间" value="<%=date%>" format="Ymd" colspan="2"/>
  				<odin:dateEdit property="end" label="经办结束时间" value="<%=date%>" format="Ymd" colspan="2"/>
  				<odin:hidden property="aac001" ></odin:hidden> 
  			</tr>
		</table>
	</odin:groupBox>


         


</div>
		<odin:gridSelectColJs name="ezd005" codeType="CZJDBM"></odin:gridSelectColJs>
		<odin:gridSelectColJs name="ezd007" codeType="EZD007"></odin:gridSelectColJs>
        <odin:gridWithPagingTool property="adf2list" title="参保人员" isFirstLoadData="false" autoFill="true" forceNoScroll="false"
		width="782" height="400" url="/com/insigma/siis/local/module/suburbiamgmt/jubaosendfinance/QuerySendInfoAction.do?method=querySendInfo">
			<odin:gridJsonDataModel id="id" root="data" totalProperty="totalCount" />
			<odin:gridJsonDataModel>
				<odin:gridDataCol name="ezd001"/>
				<odin:gridDataCol name="eac001"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aae135"/>
				<odin:gridDataCol name="ezd003"/>
				<odin:gridDataCol name="ezd005"/>
				<odin:gridDataCol name="ezd007"/>
				<odin:gridDataCol name="aae036" />
				<odin:gridDataCol name="ezd404" isLast="true"/>	
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
				<odin:gridRowNumColumn />
				<odin:gridColumn header="选择"   width="30" dataIndex="check" hidden="true" edited="true" editor="checkbox"/>
				<odin:gridColumn header="财政应收ID"  width="30" hidden="true" dataIndex="ezd001" />
				<odin:gridColumn header="姓名" width="30" dataIndex="aac003"  />
				<odin:gridColumn header="身份证" width="60" dataIndex="aae135" edited="true" />
				<odin:gridColumn header="社保编码" width="40" dataIndex="eac001"  />
				<odin:gridColumn header="街道代码" width="40" dataIndex="ezd005" editor="select"  codeType="CZJDBM" />
				<odin:gridColumn header="应收金额" width="30" dataIndex="ezd003" />
				<odin:gridColumn header="缴款状态" width="30" dataIndex="ezd007" editor="select"  codeType="EZD007" />
				<odin:gridColumn header="经办时间" width="50" dataIndex="aae036"   />
				<odin:gridColumn header="交易流水号" width="50" dataIndex="ezd404" isLast="true"  />
			</odin:gridColumnModel>
			<odin:gridJsonData>
 			{
        		data:[]   
 			} 
			</odin:gridJsonData>
		</odin:gridWithPagingTool>	
		</odin:form>
 
		

 

</odin:base>



</body>
</html>
<tags:SysCalControl/>

