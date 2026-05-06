<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>发放信息查询</title>
<odin:head/>
<script type="text/javascript" src="ImpartQuery.js"></script>
<script type="text/javascript" src="retriveAac001Stub.js"></script>
<script type="text/javascript" src="CountQueryStub.js"></script>
<script type="text/javascript" src="personQueryStub.js"></script>
<script type="text/javascript" src="<%=request.getContextPath()%>/pages/common/readexcel.js"></script>
<tags:BasicExcelReadAndExp/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:buttonForToolBar  text="统计(<U>S</U>)" handler="count" iconCls="iconToolBarBtnCompute"/>
	<odin:buttonForToolBar isLast="true"  text="查询(<U>S</U>)" handler="query" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
 <br><br>
<table>
	<tr> 
		<odin:textEdit property="search" label="失业证号" onchange="retrivePersonInfo()"></odin:textEdit>
	</tr>
</table>
<tags:BasicEmpInfo  onPersonSelected="retriveInfo" />
<odin:groupBox title="查询条件">
 	<table  width="100%">
			<odin:tabLayOut/>
       <tr>
 		    <odin:select property="eab036" label="所属镇/街道" codeType="EAB036" />   
 			<odin:select property="aac004" label="性别" codeType="AAC004" /> 
 			 <odin:textEdit   property="num"   label="享受期限"  /> 	  		     
      </tr>
	  <tr>
            <odin:select   property="aac011"   label="文化程度" codeType="AAC011"  />
 			<odin:select   property="aac005" label="民族"   codeType="AAC005"  value="01"   />	
 			<odin:select   property="aac033"  label="政治面貌"  codeType="AAC033" />  		     
      </tr>
      <tr>  
 			<odin:dateEdit property="aac006" label="出生日期"  onchange="ajc090Date(this)"/> 
 		    <odin:dateEdit property="aac006_1" label="至"  onchange="ajc090Date(this)"/> 		      
 		    <odin:select   property="ejc016"  label="停发原因"  codeType="EJC016" />  
      </tr>
      <tr>
         	<odin:dateEdit property="aae002" label="发放年月" format="Y-m"  />
            <odin:dateEdit property="aae002_1" label="至"  format="Y-m" /> 
             <odin:select   property="aae116"  label="发放状态"  codeType="AAE116" /> 
      </tr>
      <tr>
         	<odin:dateEdit property="ajc090" label="登记日期" onchange="ajc090Date(this)"/>
            <odin:dateEdit property="ajc090_1" label="至"  onchange="ajc090Date(this)"/>  	     
      </tr>
	</table>
</odin:groupBox>
<odin:groupBox title="统计">
 	<table>
 	<odin:tabLayOut/>
 		<tr>
 		<td>
 		
 		</td>
		<td colspan="2"><table><tr>
			<odin:textEdit   property="count_1"   label="本次查询共"    readonly='true'/>
			<td style="font:12px">条记录</td>
		</tr></table></td>	 
		</tr>
	</table>
</odin:groupBox>





<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ajc093" codeType="AJC093"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ejc004" codeType="EJC004"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac011" codeType="AAC011"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac005" codeType="AAC005"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac033" codeType="AAC033"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab036" codeType="EAB036"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae116" codeType="AAE116"></odin:gridSelectColJs>


<odin:toolBar property="myToolBar1">
			<odin:separator />
				<odin:fill></odin:fill>  
			<odin:separator />
				<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData1" isLast="true"></odin:buttonForToolBar> 
</odin:toolBar>	


<odin:editgrid property="gridItem"  sm="row"    topBarId="myToolBar1"         title="查询结果" autoFill="false" width="790" height="430">
<odin:gridDataModel>
  <odin:gridDataCol name="ejc001" />
  <odin:gridDataCol name="aae002" />
  <odin:gridDataCol name="aae135" />
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="aac004" />
  <odin:gridDataCol name="eae007" />       
  <odin:gridDataCol name="eae008" />       
  <odin:gridDataCol name="ajc151" />
  <odin:gridDataCol name="ajc076" />   
  <odin:gridDataCol name="hz" />   
  <odin:gridDataCol name="hjlq" />   
  <odin:gridDataCol name="aae116" />   
  <odin:gridDataCol name="eab036"  isLast="true"/>    
</odin:gridDataModel>
<odin:gridColumnModel>

<odin:gridRowNumColumn/>
  <odin:gridColumn  header="手册编号" dataIndex="ejc001" width="100" editor="text"  edited="true"  />
  <odin:gridColumn  header="发放年月" dataIndex="aae002" width="100" editor="text" />
  <odin:gridColumn  header="身份证" dataIndex="aae135" width="100" editor="text"   edited="true" />
  <odin:gridColumn  header="姓名" dataIndex="aac003" width="100" editor="text" edited="true"  />
  <odin:gridColumn  header="性别" dataIndex="aac004" width="100"  edited="false" codeType="AAC004" editor="select"/>
  <odin:gridColumn  header="发放起始时间" dataIndex="eae007" width="100"  edited="false" editor="number" />
  <odin:gridColumn  header="发放终止时间" dataIndex="eae008" edited="false"  width="100" editor="number"/>
  <odin:gridColumn  header="保险金标准" dataIndex="ajc151" width="100" editor="number"/>
  <odin:gridColumn  header="医疗补贴标准" dataIndex="ajc076" width="100" editor="number"/>
  <odin:gridColumn  header="合计发放金额" dataIndex="hz" width="100" editor="number"/> 
  <odin:gridColumn  header="应领月数" dataIndex="hjlq" width="100" editor="number"/>
   <odin:gridColumn  header="发放状态" dataIndex="aae116" width="100"  edited="false" codeType="AAE116" editor="select"/>
  <odin:gridColumn  header="户籍所在区" isLast="true" dataIndex="eab036" width="100" edited="true" codeType="EAB036" editor="select"/> 
</odin:gridColumnModel> 
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
<script>
	Ext.onReady(function(){
	
		document.all.aae002_1.value=SysParam.sysdate.format('Y-m'); //默认设置页面	
		document.all.aae002.value=SysParam.sysdate.format('Y-m'); //默认设置页面	
	
	});	
</script>
</odin:base>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl/>

