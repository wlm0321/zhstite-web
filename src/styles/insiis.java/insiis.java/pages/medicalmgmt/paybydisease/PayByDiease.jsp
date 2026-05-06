<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK" />
<title>按病种付费费用维护</title>
<odin:head />
<odin:MDParam></odin:MDParam>

</head>
<script type="text/javascript" src="PayByDiease.js"></script>
<body>
 <odin:base>
 <odin:form action="/com/insigma/siis/local/module/medicalmgmt/paybydisease/SaveAction.java?method=save">
<odin:floatDiv property="btnToolBarDiv"></odin:floatDiv>
<odin:toolBar property="btnToolBar" applyTo="btnToolBarDiv">
	<odin:fill/>

	<odin:buttonForToolBar text="保存(<U>S</U>)" handler="save" />
	<odin:separator />
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="" isLast="true"/>
</odin:toolBar>
<br>
<br>
	<odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
	<tags:BasicExcelReadAndExp/>
	<tags:BasicMedNewInfo onPersonSelected="checkRetrieAdminAudit" onPersonCleared="qingKong"/>
  	<odin:hidden property="aac001"/>
  	<odin:hidden property="aac003"/>
  	<odin:hidden property="eac001"/>
  	<odin:hidden property="akc021"/>
  	<odin:hidden property="aaz107"/>
   	<odin:hidden property="eae020"/>
   	<odin:hidden property="grid1Data"/>	
<table width="98%" >
<tr>
  <td>
	<odin:groupBox title="输入查询条件" width="778">
		<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
<!--  	   <odin:tabLayOut /> -->	
		<tr>	
		  	<td colspan="4">
			    <table> 
			    	<odin:select property="eae0201" label="险种类型" codeType="EAE020" size="15"></odin:select>
			   		<odin:select property="aka030" label="结算类型" value='2' codeType="aka030" filter="aaa102='2'" size="15" ></odin:select>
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
		
   		<td align="right" colspan="1"><odin:button text="查询(<U>Q</U>)" handler ="onQuery"  /></td>
	</tr>
		<odin:hidden property="aaa123" />
	</table>
	</odin:groupBox>
  </td>  
</tr>	
</table>

<odin:gridSelectColJs name="aac004" codeType="AAC004" ></odin:gridSelectColJs>					
 <odin:gridWithPagingTool property="grid1" topToolBar="myToolBar" title="人员医疗保险待遇支付信息"
 		pageSize="500" autoFill="false" url="/common/pageQueryAction.do?method=query"  
 		width="785" height="300" isFirstLoadData="true" forceNoScroll="false">
<odin:gridJsonDataModel>
	<odin:gridDataCol name="check" />
	<odin:gridDataCol name="aaz308" />
	<odin:gridDataCol name="aaz217" />
	<odin:gridDataCol name="costlist" />
	<odin:gridDataCol name="aae044" />
 	<odin:gridDataCol name="akb020" />
  	<odin:gridDataCol name="aac003" />
  	<odin:gridDataCol name="aac004" />
  	<odin:gridDataCol name="aae135" /> 
  	<odin:gridDataCol name="aaz216" /> 
    <odin:gridDataCol name="aae283" />
  	<odin:gridDataCol name="ake010" />
  	<odin:gridDataCol name="akc264" type="float" /> 
  	<odin:gridDataCol name="elc007" />
   	<odin:gridDataCol name="akc260" />
  	<odin:gridDataCol name="akc261" />
  	<odin:gridDataCol name="akc262" />
  	<odin:gridDataCol name="akc263" /> 
  	<odin:gridDataCol name="aaz321" />
  	<odin:gridDataCol name="aka120" />
   	<odin:gridDataCol name="aka121" />
  	<odin:gridDataCol name="ake001" />
   	<odin:gridDataCol name="ake002" />
   	<odin:gridDataCol name="eke008" />
  	<odin:gridDataCol name="akc267" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
	<odin:gridRowNumColumn />
	<odin:gridColumn  header="selectall" dataIndex="check" gridName="grid1" editor="checkbox" edited="true" />
	<odin:gridColumn  header="人员医疗结算事件ID" hidden="true" width="80" dataIndex="aaz308" />
	<odin:gridColumn  header="人员医疗就诊所在医疗机构ID" hidden="true" width="80" dataIndex="aaz217" />
    <odin:gridColumn  header="结算单" width="60" dataIndex="costlist" renderer="costList" /> 
  	<odin:gridColumn  header="就诊医院" width="160" dataIndex="aae044"  />
    <odin:gridColumn  header="医院编码" width="80" dataIndex="akb020"  />
   	<odin:gridColumn  header="姓名" dataIndex="aac003" width="140"  />
   	<odin:gridColumn  header="性别" dataIndex="aac004" editor="select"  codeType="AAC004" width="140"  />
   	<odin:gridColumn  header="身份证号" dataIndex="aae135" width="140"  />
   	<odin:gridColumn  header="结算流水号" width="80" dataIndex="aaz216" />
   	<odin:gridColumn  header="结算次序号" width="80" hidden="true" dataIndex="aae283" />
   	<odin:gridColumn  header="总费用" width="80" edited="false"  dataIndex="akc264" />
   	<odin:gridColumn  header="合计支付费用" width="80" dataIndex="elc007" />
   	<odin:gridColumn  header="超限床位费" width="80" dataIndex="akc260" />
   	<odin:gridColumn  header="除外费用" width="80" dataIndex="akc261" />
   	<odin:gridColumn  header="合计自费" width="80" dataIndex="akc262" />
   	<odin:gridColumn  header="列支费用" width="80" dataIndex="akc263" />
   	<odin:gridColumn  header="病种付费标准ID" width="80" hidden="true" dataIndex="aaz321" />
   	<odin:gridColumn  header="支付标准" width="80" dataIndex="eke008" />
   	<odin:gridColumn  header="清算费用" width="80" dataIndex="akc267" />
   	<odin:gridColumn  header="疾病编码" width="80" dataIndex="aka120" />
   	<odin:gridColumn  header="疾病名称" width="80" dataIndex="aka121" />
   	<odin:gridColumn  header="手术编码" width="90" dataIndex="ake001" />
   	<odin:gridColumn  header="手术名称" width="90" dataIndex="ake002" isLast="true"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:gridWithPagingTool>
</odin:form>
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


