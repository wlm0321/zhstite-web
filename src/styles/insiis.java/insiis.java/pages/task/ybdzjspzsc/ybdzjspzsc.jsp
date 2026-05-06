<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
	<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
	<%@ taglib uri="/WEB-INF/struts-bean.tld" prefix="bean"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<title>省基础信息维护</title>
<odin:head />
</head>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="ybdzjspzsc.js"></script>
<script type="text/javascript" src="queryStub.js"></script>
<script type="text/javascript" src="doSaveStub.js"></script>
<script type="text/javascript" src="queryac02Stub.js"></script>
<script type="text/javascript" src="querykc51Stub.js"></script>
<script type="text/javascript" src="queryByzfzStub.js"></script>
<script type="text/javascript" src="queryac02bysfzStub.js"></script>

<body>
<odin:base>
<br>
<br> 
<tags:BasicEmpInfo onPersonSelected="checkRetrieAdminAudit"/>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	 <odin:textForToolBar text="业务输入区"/>
  <odin:fill/>
  <odin:buttonForToolBar text="清屏(<u>C</u>)"  handler="clear" iconCls="iconToolBarBtnClearall"/>  
  <odin:separator />
  <odin:buttonForToolBar  text="查询(<U>Q</U>)" handler="query1" iconCls="iconToolBarBtnQuery"/> 
  <odin:separator />
  <odin:buttonForToolBar  text="单人查询(<U>Q</U>)" handler="querySFZ" iconCls="iconToolBarBtnQuery"/> 
  <odin:separator />
  <odin:buttonForToolBar  text="上传(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
  <odin:separator isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<odin:hidden property="aac001"/>
<odin:groupBox title="查询条件">
<table>
    <tr>
       <odin:textEdit property="aae135" label="身份证" ></odin:textEdit>
    </tr>
</table>
</odin:groupBox>
<odin:tab id="tab" width="100%" height="450" tabchange="change">
   <odin:tabModel> 
       <odin:tabItem title="人员基本信息" id="tab1"  ></odin:tabItem>
       <odin:tabItem title="人员参保信息" id="tab2" ></odin:tabItem>
       <odin:tabItem title="人员待遇信息" id="tab3" isLast="true"></odin:tabItem>
   </odin:tabModel>
 
   <odin:tabCont itemIndex="tab1" className="">
        <odin:gridSelectColJs name="aab301" codeType="AAA027" ></odin:gridSelectColJs> 
        <odin:gridSelectColJs name="aac004" codeType="AAC004" ></odin:gridSelectColJs> 
        <odin:gridSelectColJs name="aac005" codeType="AAC005" ></odin:gridSelectColJs> 
		<odin:editgrid property="ac01" title="明细信息" topBarId="myToolBar1" bbarId="pagetoolbar"  width="780" height="360"  >
			<odin:gridJsonDataModel >
			  	<odin:gridDataCol name="aab301"/>
				<odin:gridDataCol name="aac002"/>
			    <odin:gridDataCol name="aac058"/>
				<odin:gridDataCol name="aac147"/>
				<odin:gridDataCol name="aac161"/>
				<odin:gridDataCol name="aac003"/>
				<odin:gridDataCol name="aac004"/>
				<odin:gridDataCol name="aac005"/>
				<odin:gridDataCol name="aac006"/>
				<odin:gridDataCol name="aac067"/>
				<odin:gridDataCol name="aae005"/>
				<odin:gridDataCol name="aae006"/>
				<odin:gridDataCol name="aae007"/>
				<odin:gridDataCol name="aac042"/>
				<odin:gridDataCol name="aac043"/>
				<odin:gridDataCol name="aac044"/>
				<odin:gridDataCol name="aac060"/>
				<odin:gridDataCol name="aae138"/>
				<odin:gridDataCol name="aae550"/>
				<odin:gridDataCol name="aac001"/>
				<odin:gridDataCol name="bac011"/>
				<odin:gridDataCol name="aae041" isLast="true"/>
			</odin:gridJsonDataModel>
			<odin:gridColumnModel>
			    <odin:gridRowNumColumn />
				<odin:gridColumn  dataIndex="aab301" header="参保地行政区划编码"  editor="select" codeType="AAA027" edited="false"  width="120"/>
				<odin:gridColumn  dataIndex="aac002" header="社会保障号码" hidden="true" edited="false" width="80"/>
				<odin:gridColumn  dataIndex="aac003" header="姓名" edited="false" width="50"/>
				<odin:gridColumn  dataIndex="aac147" header="证件号码" edited="false" width="130"/> 
				<odin:gridColumn  dataIndex="aac058" header="证件类型"   edited="false" width="80"/>
				<odin:gridColumn  dataIndex="aac161" header="国家/地区代码" edited="false" width="80"/> 
				<odin:gridColumn  dataIndex="aac004" header="性别" editor="select" codeType="AAC004" edited="false" width="50"/>
				<odin:gridColumn  dataIndex="aac005" header="民族" editor="select" codeType="AAC005" edited="false" width="50"/>
				<odin:gridColumn  dataIndex="aac006" header="出生日期" edited="false" width="70"/>
				<odin:gridColumn  dataIndex="aac067" header="手机号码" edited="false" width="90"/>
				<odin:gridColumn  dataIndex="aae005" header="联系电话" edited="false" width="90"/>
				<odin:gridColumn  dataIndex="aae006" header="地址" edited="false" width="100"/>
				<odin:gridColumn  dataIndex="aae007" header="邮政编码" edited="false" width="60"/>
				<odin:gridColumn  dataIndex="aac042" header="监护人姓名" edited="false" width="60"/>
				<odin:gridColumn  dataIndex="aac043" header="监护人证件类型" edited="false" width="60"/>
				<odin:gridColumn  dataIndex="aac044" header="监护人证件号码" edited="false" width="60"/>
				<odin:gridColumn  dataIndex="aac060" header="生存状态" edited="false" width="60"/>
				<odin:gridColumn  dataIndex="aae138" header="入狱/失踪/死亡日期" edited="false" width="80"/>
				<odin:gridColumn  dataIndex="aae550" header="公安比对标志" hidden="true" edited="false" width="60"/>
				<odin:gridColumn  dataIndex="aac001" header="业务系统人员ID" hidden="true" edited="false" width="60"/>
				<odin:gridColumn  dataIndex="bac011" header="人员基准ID" hidden="true" edited="false" width="100"/>
				<odin:gridColumn  dataIndex="aae041" header="数据期别" hidden="true" edited="false" width="60" isLast="true"/>
			</odin:gridColumnModel>
				<odin:gridJsonData>
					{
				 		data:[]	
					}
				</odin:gridJsonData>
		</odin:editgrid>   
   </odin:tabCont>  
   
   <odin:tabCont itemIndex="tab2" className="">
        <table><tr><td><div id="gridDiv_grid2"></div></td></tr></table>
   </odin:tabCont>  
   <odin:tabCont itemIndex="tab3" className="">
        <table><tr><td><div id="gridDiv_grid3"></div></td></tr></table>
   </odin:tabCont>  

<odin:gridSelectColJs name="eae020" codeType="EAE020" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz025" codeType="EAZ025" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz026" codeType="EAZ026" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae016" codeType="AAE016" ></odin:gridSelectColJs>
<odin:editgrid property="ac02" applyTo="gridDiv_grid2" title="明细信息" topBarId="myToolBar1" bbarId="pagetoolbar"  autoFill="false" width="780" height="360" >
<odin:gridJsonDataModel>
		<odin:gridDataCol name="aab302"/>
		<odin:gridDataCol name="aab301"/>
		<odin:gridDataCol name="aaa027"/>
		<odin:gridDataCol name="aac001"/>
		<odin:gridDataCol name="aac058"/>
		<odin:gridDataCol name="aac147"/>
		<odin:gridDataCol name="aac003"/>
		<odin:gridDataCol name="aac031"/>
		<odin:gridDataCol name="aac008"/>
		<odin:gridDataCol name="bkz008"/>
		<odin:gridDataCol name="aac021"/>
		<odin:gridDataCol name="aae140"/>
		<odin:gridDataCol name="aae030"/>
		<odin:gridDataCol name="aae031"/>
		<odin:gridDataCol name="aab001"/>
		<odin:gridDataCol name="aab004"/>
		<odin:gridDataCol name="bac200"/>
		<odin:gridDataCol name="aac049"/>
		<odin:gridDataCol name="aac030"/>
		<odin:gridDataCol name="aaz159"/>
		<odin:gridDataCol name="baz159"/>
		<odin:gridDataCol name="aae041"  isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel> 
		<odin:gridColumn  dataIndex="aab302" header="参保地行政区划名称" edited="false"  width="120"/>
		<odin:gridColumn  dataIndex="aab301" header="参保地行政区划编码" hidden="true" edited="false" width="80"/>
		<odin:gridColumn  dataIndex="aaa027" header="统筹区编码" hidden="true" edited="false" width="80"/>
		<odin:gridColumn  dataIndex="aac001" header="业务系统人员ID" hidden="true" edited="false" width="80"/> 
		<odin:gridColumn  dataIndex="aac003" header="姓名" edited="false" width="50"/>
		<odin:gridColumn  dataIndex="aac147" header="证件号码" edited="false" width="130"/>
		<odin:gridColumn  dataIndex="aac058" header="国家/证件类型" edited="false" width="100"/>
		<odin:gridColumn  dataIndex="aac031" header="个人缴费状态" edited="false" width="80"/>
		<odin:gridColumn  dataIndex="aac008" header="参保状态" edited="false" width="60"/>
		<odin:gridColumn  dataIndex="bkz008" header="待遇状态" edited="false" width="60"/>
		<odin:gridColumn  dataIndex="aac021" header="参保身份" edited="false" width="60"/>
		<odin:gridColumn  dataIndex="aae140" header="险种类型" edited="false" width="100"/>
		<odin:gridColumn  dataIndex="aae030" header="缴费起始年月" edited="false" width="80"/>
		<odin:gridColumn  dataIndex="aae031" header="缴费截止年月" edited="false" width="80"/>
		<odin:gridColumn  dataIndex="aab001" header="单位编码" edited="false" width="80"/>
		<odin:gridColumn  dataIndex="aab004" header="单位名称" edited="false" width="120"/>
		<odin:gridColumn  dataIndex="bac200" header="参保状态变更原因" edited="false" width="90"/>
		<odin:gridColumn  dataIndex="aac049" header="首次参保年月" edited="false" width="80"/>
		<odin:gridColumn  dataIndex="aac030" header="本次参保日期" edited="false" width="80"/>
		<odin:gridColumn  dataIndex="aaz159" header="业务系统参保关系ID" hidden="true" edited="false" width="60"/>
		<odin:gridColumn  dataIndex="baz159" header="基准参保关系ID" hidden="true" edited="false" width="100"/>
		<odin:gridColumn  dataIndex="aae041" header="数据期别" hidden="true" edited="false" width="60" isLast="true"/>  
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>  
<odin:gridSelectColJs name="aab301" codeType="AAA027" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa027" codeType="AAA027" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae116" codeType="AAE100" ></odin:gridSelectColJs>
<odin:editgrid property="kc51" applyTo="gridDiv_grid3" title="明细信息" topBarId="myToolBar1" bbarId="pagetoolbar"  autoFill="false" width="780" height="360" >
<odin:gridJsonDataModel>
       <odin:gridDataCol name="aab301"/>
		<odin:gridDataCol name="aaa027"/>
		<odin:gridDataCol name="aac001"/>
		<odin:gridDataCol name="aac058"/>
		<odin:gridDataCol name="aac147"/>
		<odin:gridDataCol name="aac003"/>
		<odin:gridDataCol name="aic162"/>
		<odin:gridDataCol name="aab001"/>
		<odin:gridDataCol name="aab004"/>
		<odin:gridDataCol name="aae140"/>
		<odin:gridDataCol name="aae116"/>
		<odin:gridDataCol name="aae030"/>
		<odin:gridDataCol name="aae031"/>
		<odin:gridDataCol name="aaz178"/>
		<odin:gridDataCol name="baz178"/>
		<odin:gridDataCol name="aae041" isLast="true"/> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
        <odin:gridColumn  dataIndex="aab301" header="参保地行政区划编码" editor="select" codeType="AAA027" edited="false"  width="120"/>
		<odin:gridColumn  dataIndex="aaa027" header="统筹区编码" hidden="true" editor="select" codeType="AAA027" edited="false" width="80"/>
		<odin:gridColumn  dataIndex="aac001" header="业务系统人员ID" hidden="true" edited="false" width="80"/>
		<odin:gridColumn  dataIndex="aac003" header="姓名" edited="false" width="50"/>
		<odin:gridColumn  dataIndex="aac147" header="证件号码" edited="false" width="130"/> 
		<odin:gridColumn  dataIndex="aac058" header="证件类型" edited="false" width="80"/>
		<odin:gridColumn  dataIndex="aab001" header="单位编号" edited="false" width="80"/>
		<odin:gridColumn  dataIndex="aab004" header="单位名称" edited="false" width="120"/>
		<odin:gridColumn  dataIndex="aae140" header="险种类型" edited="false" width="60"/>
		<odin:gridColumn  dataIndex="aae116" header="待遇状态" editor="select" codeType="AAE100" edited="false" width="60"/>
		<odin:gridColumn  dataIndex="aae030" header="待遇享受开始日期" edited="false" width="100"/>
		<odin:gridColumn  dataIndex="aae031" header="待遇终止日期" edited="false" width="80"/> 
		<odin:gridColumn  dataIndex="aic162" header="离退休时间" edited="false" width="80"/>
		<odin:gridColumn  dataIndex="aaz178" header="业务系统待遇ID" hidden="true" edited="false" width="60"/>
		<odin:gridColumn  dataIndex="baz178" header="基准待遇ID" hidden="true" edited="false" width="60"/>
		<odin:gridColumn  dataIndex="aae041" header="数据期别" hidden="true" edited="false" width="60" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
</odin:tab>	
</odin:base> 
<tags:SysParam/>
</body>
</html>

