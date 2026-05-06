<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<title>基保人员医疗费用查询</title>
<odin:head />
<odin:MDParam></odin:MDParam>

<script type="text/javascript" src="medexpquery.js"></script>
<script>
 
</script>
</head>
<body>
<odin:base>
	<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
	<tags:BasicExcelReadAndExp/>
	<tags:BasicMedNewInfo onPersonSelected="checkRetrieAdminAudit" onPersonCleared="qingKong"/>
  	<odin:hidden property="aac001"/>
  	<odin:hidden property="aac003"/>
  	<odin:hidden property="eac001"/>
  	<odin:hidden property="akc021"/>
  	<odin:hidden property="aaz107"/>
   	<odin:hidden property="eae020"/>
<table width="98%" >
<tr>
  <td>
	<odin:groupBox title="输入查询条件" width="778">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
<!--  	   <odin:tabLayOut /> -->	
		<tr>	
			<td colspan="1"> 
				<odin:select property="aka077" label="退费标志" codeType="AKA077" size="15"></odin:select>
			</td>	
		  	<td colspan="4"> 
			    <table> 
			    	<odin:select property="eae0201" label="险种类型" codeType="EAE020" size="15"></odin:select>
			   		<odin:select property="aka030" label="结算类型" codeType="aka030" size="15" ></odin:select>
			   		<odin:select property="aka078" label="报销类型" codeType="AKA078" size="15"></odin:select> 
			   	</table>
		 	</td> 
		</tr> 
		<tr>
			<td colspan="3">
		   		<table>
		        	<tr>			       
		            	<odin:dateEdit property="ake010beg" onkeydown="doTab(this)" onblur="doTime(this)" label="结算日期"  size="11"  />
		              	<td nowrap>—</td>
		              	<odin:dateEdit property="ake010end" onkeydown="doTab(this)" onblur="doAae031(this)" label=""    size="11"/>
		           </tr>			
		        </table>	
			</td>	
			<td colspan="3">
			<table>
				<tr>
					<odin:select property="aae044" hideTrigger="true"   onblur="oncle(this)"
						displayField="value" minChars="2" onchange="getInfo"  
						url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos"
						editor="true" tpl="odin.showValueAndFilterCodeFtl" size="21"
						 label="定点机构"></odin:select>
					<odin:textEdit property="gaoji2" label="<a href=javascript:openQuery();>高级</a>" width="0" />					     		     		     
					<odin:select property="aae140" label="险种"  data="['20','医疗'],['30','工伤'],['40','生育'],['99','全部']" value="20" size="15" /> 
				</tr>
			</table>
			</td>
	</tr>
	<tr>
		<td colspan="3">
		   		<table>
		        	<tr>			       
						<odin:dateEdit property="aae031beg" onkeydown="doTab(this)" onblur="doTime(this)" label="结束日期"  size="11"  />
				        <td nowrap>—</td>
				        <odin:dateEdit property="aae031end" onkeydown="doTab(this)" onblur="doAae031(this)" label=""    size="11"/>
		           </tr>			
		        </table>	
			</td>
		
		<odin:textEdit property="eke054" label="年度"  size="15" ></odin:textEdit>
   		<td align="right" colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="onQuery"  /></td>
	</tr>
		<odin:hidden property="aaa123" />
	</table>
	</odin:groupBox>
  </td>  
</tr>	
</table>

<odin:gridSelectColJs name="eae020" codeType="EAE020" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka030" codeType="AKA030" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka130" codeType="AKA130" ></odin:gridSelectColJs>		
<odin:gridSelectColJs name="aka077" codeType="AKA077" ></odin:gridSelectColJs>	
<odin:gridSelectColJs name="akb022" codeType="AKB022" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ake013" codeType="AKE013" ></odin:gridSelectColJs>					
<odin:toolBar property="myToolBar">
	<odin:fill></odin:fill>
	<odin:buttonForToolBar text="导出报销记录EXCEL"   handler="expMyExcelML" tooltip="导出全部记录EXCEL"></odin:buttonForToolBar>
	<odin:separator />
	<odin:buttonForToolBar text="导出报销明细EXCEL" isLast="true" handler="expMyExcelMX" tooltip="导出全部明细EXCEL"></odin:buttonForToolBar>
</odin:toolBar>
 <odin:gridWithPagingTool property="kc25" topToolBar="myToolBar" title="人员医疗保险待遇支付台账信息" rowDbClick="openToStop"
 		pageSize="500" autoFill="false" url="/common/pageQueryAction.do?method=query"  
 		width="785" height="300" isFirstLoadData="true" forceNoScroll="false">
<odin:gridJsonDataModel>
	<odin:gridDataCol name="aae044" />
 	<odin:gridDataCol name="akb020" />
  	<odin:gridDataCol name="aka030" />
  	<odin:gridDataCol name="aka130" />
  	<odin:gridDataCol name="aaz216" /> 
  	<odin:gridDataCol name="aae030" /> 
  	<odin:gridDataCol name="aae031" />
  	<odin:gridDataCol name="ekc005" />
  	<odin:gridDataCol name="akc264" type="float" /> 
  	<odin:gridDataCol name="eke060" />
   	<odin:gridDataCol name="akc253" />
  	<odin:gridDataCol name="ekb065" />
  	<odin:gridDataCol name="ekb066" />
  	<odin:gridDataCol name="akb067" /> 
  	<odin:gridDataCol name="ake038" />
  	<odin:gridDataCol name="ake039" />
   	<odin:gridDataCol name="ake034" />
  	<odin:gridDataCol name="ake035" />
   	<odin:gridDataCol name="ake036" />
   	<odin:gridDataCol name="ake046" />
    <odin:gridDataCol name="aae283" />
  	<odin:gridDataCol name="ake026" />
  	<odin:gridDataCol name="eke024" />
  	<odin:gridDataCol name="ake043" />
  	<odin:gridDataCol name="eke048" />
  	<odin:gridDataCol name="eke046" />
  	<odin:gridDataCol name="eke045" />
  	<odin:gridDataCol name="ake029" />
  	<odin:gridDataCol name="dbbx" />
  	<odin:gridDataCol name="eke133" />
  	<odin:gridDataCol name="eke134" />
  	<odin:gridDataCol name="ake032" />
  	<odin:gridDataCol name="eae020" />
  	<odin:gridDataCol name="bcdb" />
  	<odin:gridDataCol name="eke050" />
  	<odin:gridDataCol name="ake069" />
  	<odin:gridDataCol name="elc007" />
  	<odin:gridDataCol name="aae283" />
  	<odin:gridDataCol name="aaz285" />
  	<odin:gridDataCol name="akb067" />
  	<odin:gridDataCol name="sbzf" />
    <odin:gridDataCol name="akc194"/> 
  	<odin:gridDataCol name="aka077"/>
   	<odin:gridDataCol name="XXX"/>
  	<odin:gridDataCol name="feiyong" />
    <odin:gridDataCol name="akb022" />
    <odin:gridDataCol name="ake013" />
  	<odin:gridDataCol name="costlist" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	<odin:gridRowNumColumn />
  	<odin:gridColumn  header=" " width="20" dataIndex="aka077"  codeType="AKA077" editor="select" edited="false"/>
  	<odin:gridColumn  header="险种" width="55" dataIndex="eae020" edited="false" editor="select"  codeType="EAE020" />
    <odin:gridColumn  header="结算单" width="60" dataIndex="costlist" renderer="costList" /> 
  	<odin:gridColumn  header="就诊医院" width="160" dataIndex="aae044"  />
    <odin:gridColumn  header="医院编码" width="80" dataIndex="akb020"  />
    <odin:gridColumn  header="结算类型" width="60" dataIndex="aka030" editor="select"  codeType="AKA030" edited="false"/>
   	<odin:gridColumn  header="报销类型" width="60" dataIndex="aka130"  codeType="AKA130" editor="select" edited="false"/>
   	<odin:gridColumn  header="疾病名称" width="90" dataIndex="ekc005"  />
   	<odin:gridColumn  header="结算时间" dataIndex="akc194" width="140"  />
   	<odin:gridColumn  header="开始时间" width="80" dataIndex="aae030" />
   	<odin:gridColumn  header="结束时间" width="80" dataIndex="aae031" />
   	<odin:gridColumn  header="总费用" width="80"     edited="false"   dataIndex="akc264" />
   	<odin:gridColumn  header="乙类自负" width="80" dataIndex="eke060" />
   	<odin:gridColumn  header="自费费用" width="80" dataIndex="akc253" />
   	<odin:gridColumn  header="当年账户" width="80" dataIndex="ake034" />
   	<odin:gridColumn  header="历年账户" width="80" dataIndex="ake036" />
   	<odin:gridColumn  header="共济账户" width="80" dataIndex="ake046" />
   	<odin:gridColumn  header="统筹基金" width="80" dataIndex="ake039" />
   	<odin:gridColumn  header="公务员补助" width="90" dataIndex="ake035" />
   	<odin:gridColumn  header="单位补助" width="80"     editor="number" edited="false"  dataIndex="ake026" /> 
   	<odin:gridColumn  header="二乙基金" width="80"    edited="false" dataIndex="ake032"/>
   	<odin:gridColumn  header="劳模基金" width="80" dataIndex="eke024" />
   	<odin:gridColumn  header="离休基金" width="80" dataIndex="ake043" />
   	<odin:gridColumn  header="残保基金" width="80" dataIndex="eke048" />
   	<odin:gridColumn  header="优抚基金" width="80" dataIndex="eke046" />
   	<odin:gridColumn  header="民政救助" width="80" dataIndex="eke045" />
   	<odin:gridColumn  header="补充支付" width="70" dataIndex="ake029" />
   	<odin:gridColumn  header="大病保险" width="80" dataIndex="dbbx" />
   	<odin:gridColumn  header="普通大病保险" width="80" dataIndex="eke133" />
   	<odin:gridColumn  header="备案大病保险" width="80" dataIndex="eke134" />
    <odin:gridColumn  header="个人现金支付" width="110" hidden="true" dataIndex="akb067" />
    <odin:gridColumn  header="自费现金" width="80" dataIndex="ekb066"  />
    <odin:gridColumn  header="自负现金" width="80" dataIndex="ekb065" />
    <odin:gridColumn  header="现金支付" width="80" dataIndex="akb067" />
    <odin:gridColumn  header="社保支付" width="70" dataIndex="sbzf" />
    <odin:gridColumn  header="补充大病" width="70" dataIndex="bcdb" />
    <odin:gridColumn  header="工会互助" width="80" dataIndex="eke050" />
    <odin:gridColumn  header="大病无忧" width="80" dataIndex="ake069" />
    <odin:gridColumn  header="合计报销金额" width="100" hidden="true" dataIndex="elc007" />
    <odin:gridColumn  header="报销原因" width="80" dataIndex="ake013"  codeType="AKE013" editor="select" edited="false"/>
   	<odin:gridColumn  header="费用明细" width="80" dataIndex="XXX" hidden="true"  />
    <odin:gridColumn  header="结算流水号" width="80" dataIndex="aaz216" edited="true" editor="text" renderer="copyAaz216"/>   
    <odin:gridColumn  header="结算次序号" hidden="true" width="80" dataIndex="aae283" /> 
    <odin:gridColumn  header="机构类型" width="60" dataIndex="akb022" editor="select"  codeType="AKB022" edited="false"/>
   <odin:gridColumn  header="原结算流水号" width="80" dataIndex="aaz285" edited="true" editor="text" renderer="copyAaz285" isLast="true"/> 
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>
<script type="text/javascript">
Ext.onReady(function(){
	var date =SysParam.sysdate	;
	document.all.ake010end.value=date.format('Y-m-d')	; 
	document.all.ake010beg.value=date.format('Y')+"-01-01"	;
    document.all.aac001.value='<%=request.getParameter("aac001")%>';
    var aac001=document.all.aac001.value;
    if(aac001!="null"&&aac001!=""){
		odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/common/search/GetPersonByIdAction.do?method=getPersonById',
		                   {'personId':aac001},
		                   intelligentSearch_setPersonDetails,
		                   null);
    }	
});  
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
<tags:SysParam/>


