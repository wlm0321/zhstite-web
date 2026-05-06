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

<script type="text/javascript" src="jbpaymentquery.js"></script>
<script type="text/javascript" src="getInsureCollectInfoStub.js"></script>
 <odin:window src="/sys/excel/simpleExpExcelWindow.jsp" title="导出数据" id="simpleExpWin" height="160"></odin:window>
<tags:BasicEmpInfo onPersonSelected="getPersonnelPropertys" onPersonCleared=""/>
<table width="98%" >

<tr>
  <td>	<odin:groupBox title="查询信息">
			<table border="0" id="myform1" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:select property="aae140s" label="险种" codeType="AAE140" filter ="aaa102 in('12','17')" editor ="false" size="11"/> 
			     <td>
			        <table align="center">
			           <tr>
			              <odin:dateEdit property="aae003beg" label="应缴年月" format="Ym"  size="9"/>
			              <td>--</td>
			              <odin:dateEdit property="aae003end" size="9" format="Ym"/>
			              <odin:hidden property="aac001" />
			           </tr>
			        </table>
			     </td>
			     <odin:select property="aae017" editor="true" codeType="AAE017" label="核销标志"  value="0" editor="false" size="9"></odin:select> 
			     <odin:select property="aae078" editor="true" codeType="AAE078" label="到帐标志"  size="9"></odin:select> 
			     <td><odin:button text="查询(alt+Q)"  handler="getInsureCollectInfos"/></td>              
			   </tr> 	  		   
			</table>
			<odin:hidden property="bzdzh" value="0"/>
		</odin:groupBox>   
    </td>
</tr>	
</table>
<odin:hidden property="aaz107" /> 
<odin:hidden property="akb020"/> 
<odin:hidden property="aac001"/>
 <odin:hidden property="aac003" />
  <odin:hidden property="aae135" /> 
 
  <odin:gridSelectColJs name="aae140" codeType="AAE140" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="ezd001" codeType="EZD001" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae017" codeType="AAE017" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac008" codeType="AAC008" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac031" codeType="AAC031" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaz289" codeType="AAZ289" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac050" codeType="AAC050" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae160" codeType="AAE160" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa119" codeType="AAA119" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac040" codeType="EAC040" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae100" codeType="AAE100" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aab033" codeType="AAB033" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac002" codeType="EAC002" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac066" codeType="EAC066" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac013" codeType="AAC013" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae078" codeType="AAE078" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eae020" codeType="EAE020" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz025" codeType="EAZ025" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eaz026" codeType="EAZ026" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae016" codeType="AAE016" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka130" codeType="AKA130" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa121" codeType="AAA121" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aka030" codeType="AKA030" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="eac070" codeType="EAC070" ></odin:gridSelectColJs>
<odin:gridSelectColJs name="aaa115" codeType="AAA115" ></odin:gridSelectColJs>           
  <odin:toolBar property="myToolBar">
  <odin:separator />
  <odin:fill></odin:fill>  
  <odin:separator />
  <odin:buttonForToolBar text="导出EXCEL" handler="expExcelData"></odin:buttonForToolBar>
  <odin:buttonForToolBar text="打印应征信息" handler="billPrintData" isLast="true"></odin:buttonForToolBar>   
</odin:toolBar>
<odin:editgrid  property="grid3" topBarId="myToolBar"  counting="true" grouping="true" groupCol="year"  autoFill="false"  width="783" height="436" url="/common/pageQueryAction.do?method=query"  >
	<odin:gridJsonDataModel>
	    <odin:gridDataCol name="year"/>	
	  	<odin:gridDataCol name="aae140"/>
	  	<odin:gridDataCol name="ezd001"/>
	  	<odin:gridDataCol name="aaz223"/>
	  	<odin:gridDataCol name="aae002"/>
	  	<odin:gridDataCol name="aae003"/>
	    <odin:gridDataCol name="aaa115"/>
	  	<odin:gridDataCol name="eac002"/>	    	
	  	<odin:gridDataCol name="aae078"/>
	  	<odin:gridDataCol name="aae017"/>
	  	<odin:gridDataCol name="aic020"/>
	  	<odin:gridDataCol name="eac003"/>
	  	<odin:gridDataCol name="aae058"/>
	  	<odin:gridDataCol name="aae020"/>
	  	<odin:gridDataCol name="aae022"/>
	  	<odin:gridDataCol name="aae021"/>
	  	<odin:gridDataCol name="aae023"/>	
	  	<odin:gridDataCol name="aae024"/>
	  	<odin:gridDataCol name="aae025"/>
	  	<odin:gridDataCol name="grje" type="float"/>
	  	<odin:gridDataCol name="bzdje" type="float"/>
	  	<odin:gridDataCol name="aae026"/>
	  	<odin:gridDataCol name="aae027"/>
	  	<odin:gridDataCol name="aae028"/>
	    <odin:gridDataCol name="aaz289"/>
	    <odin:gridDataCol name="aaa121"/>
	  	<odin:gridDataCol name="aae029"/>
	  	<odin:gridDataCol name="aab001" type="string"/>
        <odin:gridDataCol name="aab004"/>  
	  	<odin:gridDataCol name="aae079" isLast="true"/>
	</odin:gridJsonDataModel>
	<odin:gridColumnModel>	
    	<odin:gridRowNumColumn />
    	<odin:gridColumn  header="年度" dataIndex="year" width="60" hidden="true"/>
		<odin:gridColumn id="yes" header="应缴id" dataIndex="aaz223" width="60" hidden="true"/>
		<odin:gridColumn  header="单位编码" dataIndex="aab001" width="80" edited="false" renderer="changeToUrl3"/>	  	
		<odin:gridColumn  header="缴费月数" dataIndex="eac003" countType="sum" summaryRenderer="odin.defaultSumRender" width="60"/>
		<odin:gridColumn  header="个人应缴金额" dataIndex="aae022" countType="sum" summaryRenderer="odin.defaultSumRender" width="90"/>
		<odin:gridColumn  header="缴费档次" width="150" dataIndex="aaz289" codeType="AAZ289" editor="select" edited="false"/>
		<odin:gridColumn  header="缴费补贴" dataIndex="aae023" countType="sum" summaryRenderer="odin.defaultSumRender" width="80"/>
		<odin:gridColumn  header="缴费年限补贴" dataIndex="aae021" countType="sum" summaryRenderer="odin.defaultSumRender" width="80"/> 	
		<odin:gridColumn  header="财政补贴3%" dataIndex="grje" countType="sum" summaryRenderer="odin.defaultSumRender" width="80"/>		
		<odin:gridColumn  header="财政补贴5%" dataIndex="aae020" countType="sum"  summaryRenderer="odin.defaultSumRender" width="80"/>		
        <odin:gridColumn  header="应缴总金额" dataIndex="aae058" countType="sum" summaryRenderer="odin.defaultSumRender" width="80"/>   
        <odin:gridColumn  header="单位名称" dataIndex="aab004" width="120" edited="false"/>
		<odin:gridColumn  header="特殊属性" dataIndex="ezd001" editor="select" codeType="EZD001" edited="false" width="70"/>
		<odin:gridColumn  header="应缴年月" dataIndex="aae003" width="60"/>
		<odin:gridColumn  header="业务期" dataIndex="aae002" edited="false" width="90"/>
		<odin:gridColumn  header="人员缴费基数" dataIndex="aic020" countType="sum" summaryRenderer="odin.defaultSumRender" width="100"/>	
	  	<odin:gridColumn  header="应缴类型" dataIndex="aaa115" width="80" codeType="AAA115" editor="select" edited="false"/>
		<odin:gridColumn  header="险种类型" dataIndex="aae140" editor="select" codeType="AAE140" edited="false" width="80"/>
	 	<odin:gridColumn  header="人员应征明细类型" dataIndex="eac002" width="50" codeType="EAC002" editor="select" edited="false"/>		
	  	<odin:gridColumn  header="到账标志" dataIndex="aae078" width="80" editor="select" codeType="AAE078" edited="false"/>
	  	<odin:gridColumn  header="到账日期" dataIndex="aae079" width="80" />
	  	<odin:gridColumn  header="核销标志" dataIndex="aae017" width="80" editor="select" codeType="AAE017" edited="false" hidden="true"/>
        <odin:gridColumn  header="被征地专户金额" dataIndex="bzdje" countType="sum" summaryRenderer="odin.defaultSumRender" width="60" hidden="true"/>
	  	<odin:gridColumn  header="财政应拨款金额" dataIndex="aae024" countType="sum" summaryRenderer="odin.defaultSumRender" width="100" hidden="true" /> 	
	  	<odin:gridColumn  header="财政应拨款划账户金额" dataIndex="aae025" countType="sum" summaryRenderer="odin.defaultSumRender" width="140" hidden="true" />
	  	<odin:gridColumn  header="个人账户应缴统筹金额" dataIndex="aae026" countType="sum" summaryRenderer="odin.defaultSumRender" width="100" hidden="true" /> 	
	    <odin:gridColumn  header="业务类型" width="100" dataIndex="aaa121" codeType="AAA121" editor="select" edited="false"/>
	  	<odin:gridColumn  header="个人账户应缴筹划账金额" dataIndex="aae027" hidden="true" countType="sum" summaryRenderer="odin.defaultSumRender" width="140" isLast="true"/>
	
	</odin:gridColumnModel>
	<odin:gridJsonData>
		{
	 		data:[]	
		}
	</odin:gridJsonData>
</odin:editgrid>
  
  

</odin:base>
	<script>	

	</script>
	<script>
	Ext.onReady(function(){	
		
	});
</script>
</body>
</html>
<tags:SysParam/>

