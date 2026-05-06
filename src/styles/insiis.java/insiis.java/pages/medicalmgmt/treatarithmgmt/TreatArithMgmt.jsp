<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>医疗机构科室维护</title>
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }	
</script>
<script type="text/javascript" src="doDeleteStub.js"></script>
<script type="text/javascript" src="queryInfoStub.js"></script>
<script type="text/javascript" src="getImeStub.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="TreatArithMgmt.js"></script>
<odin:base>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text="新增"  handler="save2"/>	
	<odin:buttonForToolBar isLast="true"  text="保存" handler="save1"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<br>
<br>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/treatarithmgmt/SaveAction.do?method=save" method="post">

						<odin:gridSelectColJs name="aae100" codeType="AAE100"></odin:gridSelectColJs>
						<odin:grid property="grid1" title="待遇算法"  rowDbClick="doDbClick" autoFill="true" width="780" height="220" >
						  <odin:gridJsonDataModel >
						  <odin:gridDataCol name="eke029" />
						  <odin:gridDataCol name="eke030" />
						  <odin:gridDataCol name="aae030" />
						  <odin:gridDataCol name="aae031" />
						  <odin:gridDataCol name="aae100" isLast="true"/> 
						</odin:gridJsonDataModel>
						<odin:gridColumnModel>
						  <odin:gridColumn  header="算法ID" dataIndex="eke029" width="60"/>
						  <odin:gridColumn  header="算法名称" dataIndex="eke030" editor="text" width="150"/>
						  <odin:gridColumn  header="开始日期" dataIndex="aae030"  width="80"/>
						  <odin:gridColumn  header="终止日期" dataIndex="aae031"  width="80"/>
						  <odin:gridColumn  header="有效标志" dataIndex="aae100" width="80" codeType="AAE100" editor="select" isLast="true"/>
						</odin:gridColumnModel>
						<odin:gridJsonData>
						        {
						        	data:[]
						    	}
						</odin:gridJsonData>		
						</odin:grid> 
						
						<odin:gridSelectColJs name="eke034" codeType="EKE034"></odin:gridSelectColJs>
						<odin:gridSelectColJs name="eka014" codeType="EKA014"></odin:gridSelectColJs>
						<odin:gridSelectColJs name="aka101" codeType="AKA101"></odin:gridSelectColJs>
						<odin:gridSelectColJs name="eke082" codeType="EKE082"></odin:gridSelectColJs>
						<odin:editgrid property="grid2" title="基金分段信息" autoFill="false" width="780" rowDbClick="getInfo" height="220" >
						  <odin:gridJsonDataModel >
						  <odin:gridDataCol name="check"/>
						  <odin:gridDataCol name="aaz131" />
						  <odin:gridDataCol name="eke029" />
						  <odin:gridDataCol name="eke034" />
						  <odin:gridDataCol name="eka014" />
						  <odin:gridDataCol name="aka101" />
						  <odin:gridDataCol name="eke061" />
						  <odin:gridDataCol name="aka048" />
						  <odin:gridDataCol name="aka049" />
						  <odin:gridDataCol name="aka047" />
						  <odin:gridDataCol name="eka009" />
						  <odin:gridDataCol name="eke027" />
						  <odin:gridDataCol name="aja003" />
						  <odin:gridDataCol name="aja002" />
						  <odin:gridDataCol name="eka013" />
						  <odin:gridDataCol name="eke082" isLast="true"/> 
						</odin:gridJsonDataModel>
						<odin:gridColumnModel>
						  <odin:gridColumn  dataIndex="check" hidden="true" gridName="grid2" header="selectall" editor="checkbox" edited="true" width="30"/>
						  <odin:gridColumn hidden="true" header="分段ID" dataIndex="aaz131" width="60"/>
						  <odin:gridColumn hidden="true" header="算法ID" dataIndex="eke029" width="60"/>
						  <odin:gridColumn  header="分段名" dataIndex="eke034" codeType="EKE034" edited="false" editor="select" width="150"/>
						  <odin:gridColumn  header="医保支付类型" dataIndex="eka014" codeType="EKA014" edited="false" editor="select" width="80"/>
						  <odin:gridColumn  header="医院等级" hidden="true" dataIndex="aka101" codeType="AKA101" edited="false" editor="select" width="80"/>
						  <odin:gridColumn  header="住院次数" dataIndex="eke061"  width="60"/>
						  <odin:gridColumn  header="上限金额" dataIndex="aka048"  width="80"/>
						  <odin:gridColumn  header="下限金额" hidden="true" dataIndex="aka049"  width="80"/>
						  <odin:gridColumn  header="基金支付比例" dataIndex="aka047"  width="150"/>
						  <odin:gridColumn  header="个人自负比例" dataIndex="eka009"  width="80"/>
						  <odin:gridColumn  header="最高基金支付限额" dataIndex="eke027"  width="80"/>
						  <odin:gridColumn  header="累计缴费月数上限" hidden="true" dataIndex="aja003"  width="150"/>
						  <odin:gridColumn  header="累计缴费月数下限" hidden="true" dataIndex="aja002"  width="80"/>
						  <odin:gridColumn  header="基金支出折扣比例" dataIndex="eka013"  width="80"/>
						  <odin:gridColumn  header="年龄标志" dataIndex="eke082" codeType="EKE082" edited="false" editor="select" width="80" isLast="true"/>
						</odin:gridColumnModel>
						<odin:gridJsonData>
						        {
						        	data:[]
						    	}
						</odin:gridJsonData>		
						</odin:editgrid>    
						 
						
						
					<odin:groupBox title="基金分段明细">
						<table border="0" id="myform1" align="left" width="98"  cellpadding="0" cellspacing="0">
						   <tr>
						     <odin:select property="eke034" label="分段名" codeType="EKE034" required="true" size="20"/>
						     <odin:select property="eka014" label="医保支付类型" codeType="EKA014" required="true" size="20"/>	
						     <odin:select property="eke082" codeType="EKE082" label="年龄标志" size="20"/>	
						     <odin:hidden property="aka101"/>		 
							 <odin:hidden property="aaz131" />
							 <odin:hidden property="eke029" />
						   </tr>
						   <tr>	
						   	 <odin:textEdit property="eke061" label="住院次数" maxlength="2" size="23"/>
						     <odin:textEdit property="aka048" label="上限金额" required="true" onchange="checkAka048()" size="23"/>	
						     <odin:textEdit property="aka049" label="下限金额" required="true" onchange="checkAka049()" size="23"/>									 
						   </tr>
						   <tr>	
						   	 <odin:textEdit property="aka047" label="基金支付比例" required="true" onchange="checkEka023()" size="23"/>
						     <odin:hidden property="eka009" />	
						     <odin:textEdit property="eke027" label="最高基金支付限额" size="23"/>									 
						   	 <odin:hidden property="aja003" />
						     <odin:hidden property="aja002" />	
						     <odin:textEdit property="eka013" label="基金支出折扣比例" onchange="checkEka013()" size="23"/>									 
						   </tr>		   
						</table>
					</odin:groupBox>             			
							    
</odin:form>
<script>
	Ext.onReady(function(){
		query2();		
	});
</script>			
</odin:base>
</body>
</html>

