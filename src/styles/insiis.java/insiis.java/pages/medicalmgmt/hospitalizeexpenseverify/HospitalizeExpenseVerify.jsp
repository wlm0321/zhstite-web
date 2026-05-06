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
<title>在结算费用查询</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<script type="text/javascript" src=OraTransmitStub.js></script>
<script type="text/javascript" src="hospitalizeExpenseVerify.js"></script>
<script type="text/javascript" src="applyQueryStub.js"></script>
<script type="text/javascript" src="queryItemStub.js"></script>
<script type="text/javascript" src="queryItemLimitStub.js"></script>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">     
	<odin:fill/>
	<odin:buttonForToolBar text="试算 " handler="doSave" iconCls="iconToolBarBtnQuery" />
	<odin:separator />
	<odin:buttonForToolBar text="结算单 " handler="expList" iconCls="iconToolBarBtnAdd" isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br><br>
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
			              <odin:dateEdit property="aae030bg" label="入院时间"   onkeydown="doTab(this)" onblur="doTime(this)" size="10"  />
			              <td nowrap>—</td>
			              <odin:dateEdit property="aae030ed"  onkeydown="doTab(this)" onblur="doAae031(this)" size="10"/>
			           </tr>			
			        </table>
			     </td>
			     <td>
			      <tags:BasicPeopleInfoSimple   /></td>
			   </tr>
			   <tr>
				<table>
					<odin:textEdit property="aaz217s" label="登记流水号" disabled="false"  size="10"   />
			 		<odin:textEdit property="ekc005" label="诊断" size="15"/> 
				    <odin:select property="eae0201" label="险种类型" data="['20', '统帐二'],['24', '统帐一'],['27', '老办法'],['29', '单统'],['31', '离休'],['22', '统账'],['33', '统账（离休）'],['42', '基保'],['43', '基保（离休）'],['25','居民医保'] " size="6"/>
	        	   	<odin:select property="aka1301" label="报销类型" data="['21', '住院'],['26', '家庭病床']"  colspan="1"  size="8"/>  
					<odin:select property="aka030" label="结算类型" codeType="AKA030" colspan="1" filter="aaa102 not in ('1','4')"  size="8" value="2"/>
					<td><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
				</table>
			   </tr>
			   <odin:hidden property="akc190" />
               <odin:hidden property="aaz107" />
               <odin:hidden property="aaz216" />
               <odin:hidden property="aae283" />
               <odin:hidden property="aac003" />
               <odin:hidden property="aae135" />
			   <odin:hidden property="akb020" />
			   <odin:hidden property="aaz217" />
			   <odin:hidden property="ake010" />
			   <odin:hidden property="bcyl" />
			</table>
		</odin:groupBox>
    </td>
</tr>	
</table>
	<odin:toolBar property="myToolBar1">
		<odin:fill></odin:fill>
		<odin:buttonForToolBar text="导出报销记录EXCEL" handler="expPersonInfo"   ></odin:buttonForToolBar> 				
		<odin:separator />
		<odin:buttonForToolBar text="导出报销明细EXCEL" handler="expMyExcelMX" tooltip="导出全部明细EXCEL"  isLast="true"  ></odin:buttonForToolBar>
	</odin:toolBar>
<odin:gridSelectColJs name="aka130" codeType="aka130"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="eae020"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac004" codeType="aac004"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akc021" codeType="akc021"></odin:gridSelectColJs>
<odin:editgrid property="grihd1" autoFill="false" topBarId="myToolBar1"  title="在院就诊信息" url="/common/pageQueryAction.do?method=query"  
                         pageSize="200" width="768" height="300"  bbarId="pagetoolbar"  rowDbClick="doDbClick">
<odin:gridJsonDataModel>
	<odin:gridDataCol name="ake010" />
	<odin:gridDataCol name="aaz217" />
	<odin:gridDataCol name="aaz216" />
	<odin:gridDataCol name="aae283" />
	<odin:gridDataCol name="eac001" />
	<odin:gridDataCol name="aae135" />
	<odin:gridDataCol name="eac149" />
	<odin:gridDataCol name="eaz025s" /> 
	<odin:gridDataCol name="aac003" /> 
  	<odin:gridDataCol name="aac004" /> 
   	<odin:gridDataCol name="eae020" /> 
   	<odin:gridDataCol name="aka130" /> 
   	<odin:gridDataCol name="akc264" /> 
   	<odin:gridDataCol name="elc007" /> 
   	<odin:gridDataCol name="akb067" /> 
   	<odin:gridDataCol name="aae283" />
  	<odin:gridDataCol name="nianling" /> 
  	<odin:gridDataCol name="akc021" />
  	<odin:gridDataCol name="aaz107" />
   	<odin:gridDataCol name="aac001" />
  	<odin:gridDataCol name="akb020"/>
   	<odin:gridDataCol name="aae044"/>
  	<odin:gridDataCol name="akc190" />
  	<odin:gridDataCol name="ake023" />
  	<odin:gridDataCol name="ake024" />
  	<odin:gridDataCol name="ekc004" />
  	<odin:gridDataCol name="akc193" />
  	<odin:gridDataCol name="eke130"/>
  	<odin:gridDataCol name="sbzf"/>
   	<odin:gridDataCol name="ake029"/>
  	<odin:gridDataCol name="ake020" />
  	<odin:gridDataCol name="ekz024" />
    <odin:gridDataCol name="aab004" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />	
  	<odin:gridColumn  header="就诊结算日期"  dataIndex="ake010" hidden="true"/>
  	<odin:gridColumn  header="结算事件ID"  dataIndex="aaz216"  hidden="true" />
 	<odin:gridColumn  header="aaz107" dataIndex="aaz107" hidden="true" width="80"/>
  	<odin:gridColumn  header="aac001" dataIndex="aac001" hidden="true" width="80"/>
   	<odin:gridColumn  header="aae283" dataIndex="aae283" hidden="true" width="80"/>
   	<odin:gridColumn  header="" dataIndex="eaz025s" width="30"/>
  	<odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>
   	<odin:gridColumn  id="yes5" header="社保编号"  dataIndex="eac001" editor="text" edited="true" width="85"/>
  	<odin:gridColumn  header="身份证号" dataIndex="aae135" editor="text" edited="true" width="150"/>
  	<odin:gridColumn  header="社会保障卡号" dataIndex="eac149" editor="text" edited="true" width="90"/>
  	<odin:gridColumn  header="性别" dataIndex="aac004"  editor="select" edited="false"  width="40"/>
   	<odin:gridColumn  header="年龄" dataIndex="nianling" width="40"/>
    <odin:gridColumn  header="临床诊断" dataIndex="ekc004" width="110"/>
    <odin:gridColumn  header="疾病编码" dataIndex="akc193" width="110"/>
  	<odin:gridColumn  header="登记流水号" dataIndex="aaz217"editor="text" edited="true" width="85"/>
   	<odin:gridColumn  header="入院时间"  dataIndex="eke130" width="75"/>
    <odin:gridColumn  header="总费用" dataIndex="akc264" width="90"/>
    <odin:gridColumn  header="现金支付" dataIndex="akb067" width="70" />
    <odin:gridColumn  header="社保支付" dataIndex="sbzf" width="70"/>
    <odin:gridColumn  header="补充支付" dataIndex="ake029" width="70"/>
   	<odin:gridColumn  header="险种类型" dataIndex="eae020"   codeType="eae020" editor="select" width="60"/>
   	<odin:gridColumn  header="待遇类别"  codeType="akc021" editor="select" edited="false"  dataIndex="akc021" width="100"/>
   	<odin:gridColumn  header="工作单位"  dataIndex="aab004" width="150"/>  
	<odin:gridColumn  header="报销类型" dataIndex="aka130"  codeType="aka130" editor="select" width="60"/>
   	<odin:gridColumn  header="就诊医院"  dataIndex="aae044" width="150"/>
    <odin:gridColumn  header="就诊科室"  dataIndex="ake023" width="90"/>
  	<odin:gridColumn  header="病案号"  dataIndex="ekz024" width="80"/>
   	<odin:gridColumn  header="床位号"  dataIndex="ake020" width="80"   /> 
  	<odin:gridColumn  header="住院号" dataIndex="akc190" width="80"/> 
   	<odin:gridColumn  header="合计报销金额" dataIndex="elc007" hidden="true" width="60" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {data:[]}
</odin:gridJsonData>		
</odin:editgrid>
 <odin:toolBar property="myToolBar">
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="所有明细" isLast="true" handler="click" tooltip="所有明细"></odin:buttonForToolBar>
</odin:toolBar>
	<odin:gridSelectColJs name="aka063" codeType="aka063"></odin:gridSelectColJs>
	<odin:editgrid property="grid2"   topBarId="myToolBar"    bbarId="pagetoolbar"   title="汇总信息"   width="768" height="210" rowDbClick="doDbClick1"  autoFill="false"  pageSize="100" isFirstLoadData="true" forceNoScroll="false"  url="/common/pageQueryAction.do?method=query" >
	<odin:gridJsonDataModel>
	<odin:gridDataCol name="aaz216"/>
	<odin:gridDataCol name="aae283"/>
   	<odin:gridDataCol name="aka063"/>
   	<odin:gridDataCol name="eke050"/>
   	<odin:gridDataCol name="eke051"/>
   	<odin:gridDataCol name="eke052"/>
   	<odin:gridDataCol name="eke022"/>
   	<odin:gridDataCol name="eke053"/>
   	<odin:gridDataCol name="aaz217" isLast="true" /> 
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />
	<odin:gridColumn  header="收费类别" dataIndex="aka063" codeType="aka063" editor="select" edited="false" width="100"/>
	<odin:gridColumn  header="总费用" dataIndex="eke053" width="100"/>
	<odin:gridColumn  header="甲类费用" dataIndex="eke050" width="100"/>
	<odin:gridColumn  header="aae283" dataIndex="aae283" hidden="true" width="100"/>
	<odin:gridColumn  header="aaz216" dataIndex="aaz216" hidden="true" width="100"/>
    <odin:gridColumn  header="自费费用" dataIndex="eke052" width="100"/>
    <odin:gridColumn  dataIndex="自负费用" codeType="eke051" hidden="true" width="100"/>
    <odin:gridColumn  header="自负费用" dataIndex="eke022" edited="true" width="100"/>
   	<odin:gridColumn  header="医疗机构id" dataIndex="aaz217" hidden="true" isLast="true" width="150"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {
	        data:[]
	    }
</odin:gridJsonData>		
</odin:editgrid>
<script>	
function oncle(obj){
	if(obj.value==""){
		document.all.aaz107.value=""; 
		odin.setSelectValue("aae044","");
	}
}	
</script>
</odin:base>
</body>
</html>

