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
<title>重复费用上传</title>
<odin:head/>
</head>
<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="medrepcost.js"></script>
 
<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>

<table width="98%" >
<tr>
  <td>
      <odin:groupBox title="输入查询条件">
			<table border="0" id="table1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aae044" hideTrigger="true" displayField="value"   minChars="2" onchange="getInfo"   onblur="oncle(this)"
		     	 	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showSelCodeFtl" size="21" label="定点医疗机构">		   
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
			
				<tr>
			   	  <odin:textEdit property="akc264" label="总费用大于" size ="20"></odin:textEdit>
			   	  <odin:textEdit property="sbzf" label="社保支付大于" size="20"></odin:textEdit>
			   	  <odin:select property="ekf004" codeType="ekf004" label="管理员" disabled="false"  size="18"  ></odin:select>   	  
			    </tr>
			   <tr>
			  
				 <odin:select property="ywlx" editor="true" data="['1','门诊'],['2','住院'] ,['3','门诊规定病'],['4','家庭病床']"  label="业务类型"   size="14"></odin:select>
				   <odin:select property="eae0201" label="&nbsp;险种"     data="['20', '统帐二'],['24', '统帐一'],['27', '老办法'],['29', '单统'],['31', '离休'],['22', '统账'],['33', '统账（离休）']  " size="10" colspan="1"/>
			
				  <odin:select property="aka030" label="结算类型" codeType="AKA030" colspan="1" filter="aaa102!='4'"  size="8" value="2"/>
			 	 
				 <td colspan="3"><odin:button text="查询(<U>Q</U>)" handler ="query" /></td>
			   </tr>

               <odin:hidden property="aaz107" />
               <odin:hidden property="aaz216" />
               <odin:hidden property="aae283" />
               <odin:hidden property="aac003" />
               <odin:hidden property="aae135" />
			   <odin:hidden property="akb020"/> 
			   <odin:hidden property="aaz217" />
			   <odin:hidden property="ake010" />	
			    <odin:hidden property="bcyl" />			   
			</table>
		</odin:groupBox>
    </td>
</tr>	
</table>

 
<odin:gridSelectColJs name="aka130" codeType="aka130"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="eae020"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka077" codeType="aka077"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac004" codeType="aac004"></odin:gridSelectColJs>
<odin:gridSelectColJs name="akc021" codeType="akc021"></odin:gridSelectColJs>


<odin:toolBar property="myToolBar1">
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="导出报销明细EXCEL" handler="expMyExcelML" tooltip="导出全部明细EXCEL"></odin:buttonForToolBar>
	<odin:separator />
	<odin:buttonForToolBar text="导出报销记录EXCEL" isLast="true" handler="expMyExcelMX" tooltip="导出全部记录EXCEL"></odin:buttonForToolBar>
	
	</odin:toolBar>
<odin:gridWithPagingTool property="grihd1" autoFill="false" title="重复上传就诊信息"  topToolBar="myToolBar1"  url="/common/pageQueryAction.do?method=query"  
                         pageSize="100" width="768" height="400" rowDbClick="doDbClick">
<odin:gridJsonDataModel>
  <odin:gridDataCol name="aka077" />
  <odin:gridDataCol name="ake010" />
  <odin:gridDataCol name="aaz217" />
  <odin:gridDataCol name="aaz216" />
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aac003" /> 
   <odin:gridDataCol name="aae283" /> 
   
   <odin:gridDataCol name="eae020" /> 
   <odin:gridDataCol name="aka130" /> 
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
  <odin:gridDataCol name="eke130"/>
   <odin:gridDataCol name="eke131"/>
  <odin:gridDataCol name="ake020" />
    <odin:gridDataCol name="sbzf"/>
   <odin:gridDataCol name="ake029"/>
     <odin:gridDataCol name="akc194"/>
    <odin:gridDataCol name="costlist"  />
    <odin:gridDataCol name="aab004" isLast="true" />
</odin:gridJsonDataModel>
<odin:gridColumnModel>
<odin:gridRowNumColumn />	
  <odin:gridColumn  header="就诊结算日期"  dataIndex="ake010" hidden="true"/>
  <odin:gridColumn  header="就诊事件ID"    dataIndex="aaz217" hidden="true"/>
  <odin:gridColumn  header="结算事件ID"    dataIndex="aaz216"   hidden="true" />
  <odin:gridColumn  header="结算次序号"     dataIndex="aae283"  hidden="true"  />
 <odin:gridColumn  header=" " dataIndex="aka077"  codeType="aka077" editor="select" edited="false"   width="20"/>
   <odin:gridColumn  header="结算单" width="50" dataIndex="costlist" renderer="costList" /> 
  <odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>
  <odin:gridColumn  id="yes5" header="社保编号"  dataIndex="eac001"  width="80"/>
  <odin:gridColumn  header="性别" dataIndex="aac004"  editor="select" edited="false"  width="40"/>
  <odin:gridColumn  header="年龄" dataIndex="nianling" width="40"/>
 <odin:gridColumn  header="诊断疾病" dataIndex="ekc005" width="110"/> 
      <odin:gridColumn  header="结算时间" dataIndex="akc194" width="112"  />
 
   <odin:gridColumn  header="开始时间"  dataIndex="eke130" width="75"/>
    <odin:gridColumn  header="结束时间"  dataIndex="eke131" width="75"/>
     <odin:gridColumn  header="总费用" dataIndex="akc264" width="90"/>
    <odin:gridColumn  header="现金支付" dataIndex="akb067" width="70" />
    <odin:gridColumn  header="社保支付" dataIndex="sbzf" width="70"/>
    <odin:gridColumn  header="补充支付" dataIndex="ake029" width="70"/>
   <odin:gridColumn  header="险种类型" dataIndex="eae020"   codeType="eae020" editor="select" width="60"/>
   <odin:gridColumn  header="待遇类别"  codeType="akc021" editor="select" edited="false"  dataIndex="akc021" width="100"/>
 
 
   <odin:gridColumn  header="工作单位"  dataIndex="aab004" width="130" hidden="true"  />  
 
   <odin:gridColumn  header="报销类型" dataIndex="aka130"  codeType="aka130" editor="select" width="60"/>
   
  <odin:gridColumn  header="就诊医院"  dataIndex="aae044" width="120"/>
   <odin:gridColumn  header="就诊科室"  dataIndex="ake023" width="80"/>
 
  
  <odin:gridColumn  header="住院号" dataIndex="akc190" width="60"/>
  <odin:gridColumn  header="床位号"  dataIndex="ake020" width="80"  />  
 
  <odin:gridColumn  header="病案号"  dataIndex="ekz024" width="80"/>
 
 
    
   <odin:gridColumn  header="合计报销金额" dataIndex="elc007" hidden="true" width="60" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
        {data:[]}
</odin:gridJsonData>		
</odin:gridWithPagingTool>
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

