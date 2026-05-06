<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312" />
<title>已结算费用查询</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="hospitalizeexpenseverifyquery.js"></script>
<script type="text/javascript" src="applyQueryStub.js"></script>
<script type="text/javascript" src="queryItemStub.js"></script>
<script type="text/javascript" src="queryItemLimitStub.js"></script>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<table width="98%" >
<tr>
  <td>
      <odin:groupBox title="输入查询条件">
		<table border="0" id="table1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			<tr>
				<odin:select property="aae044" hideTrigger="true" displayField="value"   minChars="2" onchange="getInfo"   onblur="oncle(this)"
		     	 	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showSelCodeFtl" size="32" label="医院">		   
  		 	    </odin:select>	
  		 	     <td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
				 
				 <td colspan="3">
			        <table>
			           <tr>			       
			              <odin:dateEdit property="aae030bg" label="结算时间"   onkeydown="doTab(this)" onblur="doTime(this)" size="10"  />
			              <td nowrap>—</td>
			              <odin:dateEdit property="aae030ed"  onkeydown="doTab(this)" onblur="doAae031(this)" size="10"/>
			           </tr>			
			        </table>
			     </td>
			       <tags:BasicPeopleInfoSimple  inputWidth="130"   />
			   	</tr>
			  <table>   
			   <tr>
   			   	<odin:textEdit property="aaz216s" label="结算流水号" disabled="false"  size="10"   />  
   			   	<odin:select property="aka077" codeType="AKA077" label="退费标志" disabled="false"  size="10"   ></odin:select>
				 <odin:select property="ywlx" editor="true" data="['1','门诊'],['2','住院'],['3','门诊规定病'],['4','家庭病床'],['5','慢性病门诊']"  label="业务类型"   size="6"></odin:select>
				   <odin:select property="eae0201" label="&nbsp;险种" data="['20','统帐二'],['24','统帐一'],['27','老办法'],['29','单统'],['31','离休'],['22','统账'],['33','统账(离休)'],['42','基保'],['43','基保(离休)'],['44','基保(老办法)'],['25','居民医保']  " size="8"  />
				  <odin:select property="aka030" label="结算类型" codeType="AKA030" colspan="1" filter="aaa102!='4'"  size="8" value="2"/>
  			   </tr>
  			   <odin:select property="aka042" label="入院类型" codeType="AKA042" ></odin:select>
  			    <td><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
 			   </table>	
 			</table>
		</odin:groupBox>
    </td>
</tr>	
</table>
<!-- <odin:textEdit property="sql" label="sql" disabled="false"  size="10"   />    -->

<odin:hidden property="aaz107" />
<odin:hidden property="aaz216" />
<odin:hidden property="aae283" />
<odin:hidden property="aac003" />
<odin:hidden property="aae135" />
<odin:hidden property="akb020"/> 
<odin:hidden property="aaz217" />
<odin:hidden property="ake010" />	
<odin:hidden property="bcyl" />
<odin:toolBar property="myToolBar1">
<odin:fill></odin:fill>
<odin:buttonForToolBar text="导出报销记录EXCEL" handler="expPersonInfo"   ></odin:buttonForToolBar> 				
<odin:separator />
<odin:buttonForToolBar text="导出报销明细EXCEL" handler="expMyExcelMX" tooltip="导出全部明细EXCEL"  isLast="true"  ></odin:buttonForToolBar>
		        
</odin:toolBar>
<odin:gridSelectColJs name="aka130" codeType="aka130"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="eae020"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka077" codeType="aka077"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac004" codeType="aac004"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akc021" codeType="akc021"></odin:gridSelectColJs>
<odin:editgrid property="grihd1" autoFill="false" title="已结算就诊信息" topBarId="myToolBar1"  
		url="/common/pageQueryAction.do?method=query" sm="row" bbarId="pagetoolbar"
		pageSize="200" width="768" height="320" rowDbClick="doDbClick">
<odin:gridJsonDataModel>
  	<odin:gridDataCol name="aka077" />
  	<odin:gridDataCol name="ake010" />
  	<odin:gridDataCol name="aaz217" />
  	<odin:gridDataCol name="aaz216" />
  	<odin:gridDataCol name="eac001" />
  	<odin:gridDataCol name="eaz025s" /> 
  	<odin:gridDataCol name="aac003" /> 
  	<odin:gridDataCol name="aae135" /> 
   	<odin:gridDataCol name="aae283" /> 
   	<odin:gridDataCol name="eae020" /> 
   	<odin:gridDataCol name="aka130" /> 
   	<odin:gridDataCol name="eke052" /> 
   	<odin:gridDataCol name="eke060" /> 
  	<odin:gridDataCol name="aka151" />
   	<odin:gridDataCol name="akb081" /> 
   	<odin:gridDataCol name="lzfy" /> 
   	<odin:gridDataCol name="akc264" /> 
   	<odin:gridDataCol name="elc007" /> 
   	<odin:gridDataCol name="akb067" /> 
  	<odin:gridDataCol name="aac004" /> 
  	<odin:gridDataCol name="nianling" /> 
  	<odin:gridDataCol name="akc021" />
  	<odin:gridDataCol name="akb020"/>
   	<odin:gridDataCol name="aae044"/>
  	<odin:gridDataCol name="akc190" />
  	<odin:gridDataCol name="ake023" />
  	<odin:gridDataCol name="ake024" />
  	<odin:gridDataCol name="ekc005" />
  	<odin:gridDataCol name="akc196" />
    <odin:gridDataCol name="gad001" />
    <odin:gridDataCol name="gah001" />
    <odin:gridDataCol name="gag002" />
  	<odin:gridDataCol name="eke130"/>
   	<odin:gridDataCol name="eke131"/>
  	<odin:gridDataCol name="ake020" />
  	<odin:gridDataCol name="ekz024" />
    <odin:gridDataCol name="sbzf"/>
   	<odin:gridDataCol name="ake029"/>
	<odin:gridDataCol name="akc194"/>
	<odin:gridDataCol name="costlist"  />
   	<odin:gridDataCol name="ake034" />
   	<odin:gridDataCol name="ake036" />
   	
   	<odin:gridDataCol name="ake046" />
  	
  	<odin:gridDataCol name="ake039" />
  	<odin:gridDataCol name="ake035" />
  	<odin:gridDataCol name="ake026" />
  	<odin:gridDataCol name="eke024" />
  	<odin:gridDataCol name="ake043" />
  	<odin:gridDataCol name="ake032" />
  	<odin:gridDataCol name="ekb065" />
  	<odin:gridDataCol name="ekb066" />
  	<odin:gridDataCol name="eke048" />
  	<odin:gridDataCol name="eke045" />
  	<odin:gridDataCol name="eke046" />
  	<odin:gridDataCol name="eke047" />
  	<odin:gridDataCol name="bcdb" />
  	<odin:gridDataCol name="dbbx" />
  	<odin:gridDataCol name="eke133" />
  	<odin:gridDataCol name="eke134" />
  	<odin:gridDataCol name="eke050" />
  	<odin:gridDataCol name="ake069"  />
	<odin:gridDataCol name="aab004" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />	
	<odin:gridColumn  header="就诊结算日期"  dataIndex="ake010" hidden="true"/>
  	<odin:gridColumn  header="就诊事件ID"    dataIndex="aaz217" hidden="true"/>
  	<odin:gridColumn  header="结算次序号"     dataIndex="aae283"  hidden="true"  />
 	<odin:gridColumn  header=" " dataIndex="aka077"  codeType="aka077" editor="select" edited="false"   width="20"/>
   	<odin:gridColumn  header="结算单" width="50" dataIndex="costlist" renderer="costList" /> 
   	<odin:gridColumn  header="" dataIndex="eaz025s" width="30"/>
  	<odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>
  	<odin:gridColumn  id="yes5" header="社保编号"  dataIndex="eac001" edited="true" editor="text" width="80"/>
  	<odin:gridColumn  header="身份证" dataIndex="aae135" edited="true" editor="text" width="120"/>
  	<odin:gridColumn  header="性别" dataIndex="aac004"  editor="select" edited="false"  width="40"/>
  	<odin:gridColumn  header="年龄" dataIndex="nianling" width="40"/>
 	<odin:gridColumn  header="诊断疾病" dataIndex="ekc005" width="110"/> 
 	<odin:gridColumn  header="疾病编码" dataIndex="akc196" width="110"/>
 	<odin:gridColumn  header="医师国家编码" dataIndex="gad001" width="110"/> 
 	<odin:gridColumn  header="门诊慢特病国家编码" dataIndex="gah001" width="110"/>
 	<odin:gridColumn  header="日间手术疾病编码" dataIndex="gag002" width="110"/>    
  	<odin:gridColumn  header="结算流水号" dataIndex="aaz216" edited="true" editor="text" width="85"/>
    <odin:gridColumn  header="结算时间" dataIndex="akc194" width="112"  />
   	<odin:gridColumn  header="开始时间"  dataIndex="eke130" width="75"/>
    <odin:gridColumn  header="结束时间"  dataIndex="eke131" width="75"/>
    <odin:gridColumn  header="床日数" dataIndex="eke052" width="60"/>
    <odin:gridColumn  header="乙类自负" dataIndex="eke060" width="80"/>
    <odin:gridColumn  header="起付线" dataIndex="aka151" width="70"/>
    <odin:gridColumn  header="医保费用" dataIndex="akb081" width="90"/>
    <odin:gridColumn  header="列支费用" dataIndex="lzfy" width="90"/>
    <odin:gridColumn  header="总费用" dataIndex="akc264" width="90"/>
   	<odin:gridColumn  header="当年账户" width="80" dataIndex="ake034" />
   	<odin:gridColumn  header="历年账户" width="80" dataIndex="ake036" />
   	
   	<odin:gridColumn  header="共济账户" width="80" dataIndex="ake046" />
   	
   	<odin:gridColumn  header="统筹基金" width="80" dataIndex="ake039" />
   	<odin:gridColumn  header="公务员补助" width="90" dataIndex="ake035" />
   	<odin:gridColumn  header="单位补助" width="80" editor="number" edited="false"  dataIndex="ake026" /> 
   	<odin:gridColumn  header="二乙基金" width="80" edited="false" dataIndex="ake032"/>
   	<odin:gridColumn  header="劳模基金" width="80" dataIndex="eke024" />
   	<odin:gridColumn  header="离休基金" width="80" dataIndex="ake043" />
   	<odin:gridColumn  header="残联基金" width="80" dataIndex="eke048" />
   	<odin:gridColumn  header="优抚基金" width="80" dataIndex="eke046" />
   	<odin:gridColumn  header="民政救助" width="80" dataIndex="eke045" />
   	<odin:gridColumn  header="补充保险" width="80" dataIndex="ake029" />
   	<odin:gridColumn  header="大病保险" width="80" dataIndex="dbbx" />
   	<odin:gridColumn  header="普通大病保险" width="80" dataIndex="eke133" />
   	<odin:gridColumn  header="备案大病保险" width="80" dataIndex="eke134" />
    <odin:gridColumn  header="自费现金" width="80" dataIndex="ekb066" />
    <odin:gridColumn  header="自负现金" width="80" dataIndex="ekb065" />
    <odin:gridColumn  header="现金支付" dataIndex="akb067" width="70" />
    <odin:gridColumn  header="社保支付" dataIndex="sbzf" width="70"/>
    <odin:gridColumn  header="补充大病" dataIndex="bcdb" width="70"/>
    <odin:gridColumn  header="工会互助" width="80" dataIndex="eke050" />
    <odin:gridColumn  header="大病无忧" width="80" dataIndex="ake069" />
    <odin:gridColumn  header="合计支付" dataIndex="elc007" width="70"/>
   	<odin:gridColumn  header="险种类型" dataIndex="eae020"   codeType="eae020" editor="select" width="60"/>
   	<odin:gridColumn  header="待遇类别" codeType="akc021" editor="select" edited="false"  dataIndex="akc021" width="100"/>
   	<odin:gridColumn  header="工作单位" dataIndex="aab004" width="130" />  
   	<odin:gridColumn  header="报销类型" dataIndex="aka130"  codeType="aka130" editor="select" width="60"/>
  	<odin:gridColumn  header="就诊医院" dataIndex="aae044" width="120"/>
   	<odin:gridColumn  header="就诊科室" dataIndex="ake023" width="80"/>
  	<odin:gridColumn  header="病案号" dataIndex="ekz024" width="80"/>
  	<odin:gridColumn  header="床位号" dataIndex="ake020" width="80"  />  
  	<odin:gridColumn  header="住院号" dataIndex="akc190" width="60" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {data:[]}
</odin:gridJsonData>		
</odin:editgrid>
		 <odin:gridSelectColJs name="aka063" codeType="aka063"></odin:gridSelectColJs>
<odin:toolBar property="myToolBar">
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="所有明细" isLast="true" handler="click" tooltip="所有明细"></odin:buttonForToolBar>
 
</odin:toolBar>
	<odin:editgrid property="grid2"  topBarId="myToolBar"   bbarId="pagetoolbar"  title="收费类别汇总信息"   
		width="768" height="210" rowDbClick="doDbClick1"  autoFill="false"  pageSize="100" 
		isFirstLoadData="true" forceNoScroll="false"  url="/common/pageQueryAction.do?method=query" >
	   <odin:gridJsonDataModel>
   	<odin:gridDataCol name="aka063"/>
   	<odin:gridDataCol name="eke050"/>
   	<odin:gridDataCol name="eke051"/>
   	<odin:gridDataCol name="eke052"/>
   	<odin:gridDataCol name="eke022"/>
   	<odin:gridDataCol name="eke053"/>
   	<odin:gridDataCol name="aaz216"/>
   	<odin:gridDataCol name="aae283"/>
   	<odin:gridDataCol name="aaz217"  isLast="true" /> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
   	<odin:gridColumn  header="费用类别" dataIndex="aka063"  codeType="aka063" editor="select"  edited="false"  width="100"/>
   	<odin:gridColumn  header="总费用" dataIndex="eke053"    width="100"/>
   	<odin:gridColumn  header="甲类费用" dataIndex="eke050"  width="100"/>
   	<odin:gridColumn  header="乙类费用" dataIndex="eke051"  hidden="true"  width="100"/>
   	<odin:gridColumn  header="乙类自负" dataIndex="eke022"  edited="true"  width="100"/>
	<odin:gridColumn  header="自费费用" dataIndex="eke052"  width="100"/>
   	<odin:gridColumn  header="结算id" dataIndex="aaz216" hidden="true"  width="100"/>
   	<odin:gridColumn  header="次序号" dataIndex="aae283" hidden="true"  width="100"/>
   	<odin:gridColumn  header="医疗机构id" dataIndex="aaz217"  hidden="true"  isLast="true"   width="150"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:editgrid>
<!--<odin:textEdit property="qsql" label="查询语句" size="10"   />  -->
</odin:base>
<script>	
function oncle(obj){
	if(obj.value==""){
		document.all.aaz107.value=""; 
		odin.setSelectValue("aae044","");
	}
}	
Ext.onReady(function(){	
	var date=SysParam.sysdate;
	var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	var sysdate=date.getFullYear()+"-"+(mm)+"-"+dd;		
	document.all.aae030bg.value=sysdate;	
	document.all.aae030ed.value=sysdate;
});
</script>
</body>
</html>
<tags:SysParam/>

