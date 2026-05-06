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
<title>已结算费用明细查询</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="expensedetailquery.js"></script>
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
   			   	<odin:textEdit property="aaz216s" label="结算流水号" disabled="false"  size="10" />  
   			   	<odin:select property="aka077" codeType="AKA077" label="退费标志" disabled="false" size="10" />
				
				<odin:select property="ywlx" editor="true" data="['1','门诊'],['2','住院'],['3','门诊规定病'],['4','家庭病床']"  label="业务类型" size="6"></odin:select>
				<odin:select property="eae0201" label="&nbsp;险种" data="['20','统帐二'],['24','统帐一'],['27','老办法'],['29','单统'],['31','离休'],['22','统账'],['33','统账(离休)'],['42','基保'],['43','基保(离休)'],['44','基保(老办法)']  " size="8"  />
				<odin:select property="aka030" label="结算类型" codeType="AKA030" colspan="1" filter="aaa102!='4'"  size="8" value="2"/>	
  			  </tr>
  			    <odin:select property="aka042" label="入院类型" codeType="AKA042" />
  			    <td><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>  
 			</table>	
 		  </table>
		</odin:groupBox>
    </td>
</tr>	
</table>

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
<odin:editgrid property="grid" autoFill="false" title="已结算就诊明细信息" topBarId="myToolBar1"  
			url="/common/pageQueryAction.do?method=query" sm="row"  bbarId="pagetoolbar"
                         pageSize="200" width="768" height="320" rowDbClick="doDbClick">
<odin:gridJsonDataModel>
  	<odin:gridDataCol name="aaz217" />
   	<odin:gridDataCol name="aae283" /> 
  	<odin:gridDataCol name="aka077" />
	<odin:gridDataCol name="costlist"  />
  	<odin:gridDataCol name="aac003" /> 
  	<odin:gridDataCol name="eac001" />
  	<odin:gridDataCol name="aae135" /> 
  	<odin:gridDataCol name="aac004" /> 
  	<odin:gridDataCol name="nianling" /> 
  	<odin:gridDataCol name="ekc005" />
  	<odin:gridDataCol name="aaz216" />
	<odin:gridDataCol name="akc194"/>
  	<odin:gridDataCol name="eke130"/>
   	<odin:gridDataCol name="eke131"/>
   	<odin:gridDataCol name="akc264" /> 
   	<odin:gridDataCol name="akb067" /> 
    <odin:gridDataCol name="sbzf"/>
   	<odin:gridDataCol name="ake029"/>
   	<odin:gridDataCol name="elc007" /> 
  	
   	<odin:gridDataCol name="cw" /> 
   	<odin:gridDataCol name="jc" /> 
   	<odin:gridDataCol name="fs" /> 
  	<odin:gridDataCol name="hy"/>
   	<odin:gridDataCol name="zhil"/>
  	<odin:gridDataCol name="sx" />
  	<odin:gridDataCol name="sy" />
  	<odin:gridDataCol name="ss" />
  	<odin:gridDataCol name="mz" />
  	<odin:gridDataCol name="cl" />
   	<odin:gridDataCol name="hl" />
   	<odin:gridDataCol name="gh" />
  	<odin:gridDataCol name="zhenl" />
  	<odin:gridDataCol name="zs" />
  	<odin:gridDataCol name="qt" />
  	<odin:gridDataCol name="xy" />
  	<odin:gridDataCol name="zchengy" />
  	<odin:gridDataCol name="zcaoy" />
  	<odin:gridDataCol name="jczl" />
  	<odin:gridDataCol name="mlncl" />
  	<odin:gridDataCol name="mlwcl" />
  	<odin:gridDataCol name="mlncjzl" />
  	<odin:gridDataCol name="mlwcjzl" />
  	<odin:gridDataCol name="mlnfwss" />
  	<odin:gridDataCol name="mlwfwss" />
  	<odin:gridDataCol name="yp" />
  	<odin:gridDataCol name="mlnyp" />
  	<odin:gridDataCol name="mlwyp" />
  	<odin:gridDataCol name="jlyp" />
  	<odin:gridDataCol name="ylyp" />
  	<odin:gridDataCol name="flyp" />
  	<odin:gridDataCol name="zl" />
  	<odin:gridDataCol name="mlnzl" />
  	<odin:gridDataCol name="mlwzl" />
  	<odin:gridDataCol name="jlzl" />
  	<odin:gridDataCol name="ylzl" />
  	<odin:gridDataCol name="flzl" />
  	
   	<odin:gridDataCol name="eae020" /> 
  	<odin:gridDataCol name="akc021" />
   	<odin:gridDataCol name="aka130" /> 
	<odin:gridDataCol name="aka030" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />	
  	<odin:gridColumn  header="就诊事件ID" dataIndex="aaz217" hidden="true" />
  	<odin:gridColumn  header="结算次序号" dataIndex="aae283" hidden="true" />
 	<odin:gridColumn  header=" " dataIndex="aka077" codeType="aka077" editor="select" edited="false" width="20"/>
   	<odin:gridColumn  header="结算单" width="50" dataIndex="costlist" renderer="costList" /> 
  	<odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>
  	<odin:gridColumn  id="yes5" header="社保编号" dataIndex="eac001" edited="true" editor="text" width="80"/>
  	<odin:gridColumn  header="身份证" dataIndex="aae135" edited="true" editor="text" width="120"/>
  	<odin:gridColumn  header="性别" dataIndex="aac004"  editor="select" edited="false"  width="40"/>
  	<odin:gridColumn  header="年龄" dataIndex="nianling" width="40"/>
 	<odin:gridColumn  header="诊断疾病" dataIndex="ekc005" width="110"/> 
  	<odin:gridColumn  header="结算流水号" dataIndex="aaz216" edited="true" editor="text" width="85"/>
    <odin:gridColumn  header="结算时间" dataIndex="akc194" width="112"  />
   	<odin:gridColumn  header="开始时间" dataIndex="eke130" width="75"/>
    <odin:gridColumn  header="结束时间" dataIndex="eke131" width="75"/>
    <odin:gridColumn  header="总费用" dataIndex="akc264" width="90"/>
    <odin:gridColumn  header="现金支付" dataIndex="akb067" width="70" />
    <odin:gridColumn  header="社保支付" dataIndex="sbzf" width="70"/>
    <odin:gridColumn  header="补充支付" dataIndex="ake029" width="70"/>
    <odin:gridColumn  header="合计支付" dataIndex="elc007" width="70"/>
    
    <odin:gridColumn  header="床位费" dataIndex="cw" width="60"/>
    <odin:gridColumn  header="检查费" dataIndex="jc" width="80"/>
    <odin:gridColumn  header="放射费" dataIndex="fs" width="90"/>
   	<odin:gridColumn  header="化验费" width="80" dataIndex="hy" />
   	<odin:gridColumn  header="治疗费" width="80" dataIndex="zhil" />
   	<odin:gridColumn  header="输血费" width="80" dataIndex="sx" />
   	<odin:gridColumn  header="输氧费" width="90" dataIndex="sy" />
   	<odin:gridColumn  header="手术费" width="80" editor="number" edited="false"  dataIndex="ss" /> 
   	<odin:gridColumn  header="麻醉费" width="80" edited="false" dataIndex="mz"/>
   	<odin:gridColumn  header="材料费" width="80" dataIndex="cl" />
   	<odin:gridColumn  header="护理费" width="80" dataIndex="hl" />
    <odin:gridColumn  header="挂号费" width="80" dataIndex="gh" />
    <odin:gridColumn  header="诊疗费" width="80" dataIndex="zhenl" />
    <odin:gridColumn  header="注射费" width="80" dataIndex="zs" />
    <odin:gridColumn  header="其他费" width="80" dataIndex="qt" />
    <odin:gridColumn  header="西药费" width="80" dataIndex="xy" />
    <odin:gridColumn  header="中成药费" width="80" dataIndex="zchengy" />
    <odin:gridColumn  header="中草药费" width="80" dataIndex="zcaoy" />
    <odin:gridColumn  header="检查治疗费" width="80" dataIndex="jczl" />
    <odin:gridColumn  header="目录内材料费" width="80" dataIndex="mlncl" />
    <odin:gridColumn  header="目录外材料费" width="80" dataIndex="mlwcl" />
    <odin:gridColumn  header="目录内检查治疗费" width="100" dataIndex="mlncjzl" />
    <odin:gridColumn  header="目录外检查治疗费" width="100" dataIndex="mlwcjzl" />
    <odin:gridColumn  header="目录内服务设施费" width="100" dataIndex="mlnfwss" />
    <odin:gridColumn  header="目录外服务设施费" width="100" dataIndex="mlwfwss" />
    <odin:gridColumn  header="药品费" width="80" dataIndex="yp" />
    <odin:gridColumn  header="目录内药品费" width="80" dataIndex="mlnyp" />
    <odin:gridColumn  header="目录外药品费" width="80" dataIndex="mlwyp" />
    <odin:gridColumn  header="甲类药品" width="80" dataIndex="jlyp" />
    <odin:gridColumn  header="乙类药品" width="80" dataIndex="ylyp" />
    <odin:gridColumn  header="非类药品" width="80" dataIndex="flyp" />
    <odin:gridColumn  header="诊疗费" width="80" dataIndex="zl" />
    <odin:gridColumn  header="目录内诊疗费" width="80" dataIndex="mlnzl" />
    <odin:gridColumn  header="目录外诊疗费" width="80" dataIndex="mlwzl" />
    <odin:gridColumn  header="甲类诊疗" width="80" dataIndex="jlzl" />
    <odin:gridColumn  header="乙类诊疗" width="80" dataIndex="ylzl" />
    <odin:gridColumn  header="非类诊疗" width="80" dataIndex="flzl" />
    
   	<odin:gridColumn  header="险种类型" dataIndex="eae020"   codeType="eae020" editor="select" width="60"/>
   	<odin:gridColumn  header="待遇类别" codeType="akc021" editor="select" edited="false"  dataIndex="akc021" width="100"/>
   	<odin:gridColumn  header="业务类型" dataIndex="aka130" codeType="aka078" editor="select" width="60"/>
  	<odin:gridColumn  header="结算类型" dataIndex="aka030" width="60" isLast="true"/>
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

