<%@ page language="java" contentType="text/html; charset=GBK" pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>单病种结算审核</title>
<odin:head />
</head>

<body>
<odin:base>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="especialDiseaseCalcVerify.js"></script>
<script type="text/javascript" src="getEspecialDiseaseCalcStub.js"></script>

<script>
		      function doSave1()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>

<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:fill/>
	<odin:buttonForToolBar  text="审核通过(<U>S</U>)"  handler="doSave" iconCls="iconToolBarBtnSave"/>
	<odin:separator />
	<odin:buttonForToolBar  text="审核不通过(<U>U</U>)"  handler="doUnSave" iconCls="iconToolBarBtnSave"/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar  text=""  isLast="true"/>
</odin:toolBar>
<odin:floatDiv property="floatToolDiv" ></odin:floatDiv>
<br>
<br>
<table width="98%" align="center">
<tr>
  <td>
<odin:form action="/com/insigma/siis/local/module/medicalmgmt/especialdiseasecalcverify/VerfyKfz3Action.do?method=verfyKfz3" method="post">
<odin:groupBox title="查询条件">
	<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
	   <tr>		       
	     <td colspan="2">
			        <table>
			           <tr>			       
			              <odin:dateEdit property="ake010bg" label="结算日期" required="true" onkeydown="doTab(this)" onblur="doTime(this)" size="10"  />
			              <td nowrap>—</td>
			              <odin:dateEdit property="ake010ed"  onkeydown="doTab(this)" onblur="doAae031(this)" size="10"/>
			           </tr>			
			        </table>
				</td>
				<td>
				    <odin:select property="aae044" hideTrigger="true" displayField="value" required="true" minChars="2" onchange="getInfo" 
				    	url="/com/insigma/siis/local/module/common/search/SearchHosAction.do?method=searchHos" editor="true" tpl="odin.showSelCodeFtl" size="20" label="定点医疗机构">		   
		  		 	</odin:select>	
	  		 	</td>
	  		 	<td><a href=javascript:openQuery();><font size="2">高级</font></a></td>
	  		 	<td align="center"><odin:button text="查询" handler ="doQuery" /></td>
	  		 	<odin:hidden property="aaz107"/>
				<odin:hidden property="akb020"/>
				<odin:hidden property="aae030"/>
				<odin:hidden property="aae031"/>
				<odin:hidden property="akb094"/>
				<odin:hidden property="aae013"/>
				<odin:hidden property="eaz024"/>
				<odin:hidden property="flag"/>
	   </tr>
	</table>
</odin:groupBox>  
</odin:form>
	
<odin:grid property="grid1" autoFill="false" title="单病种结算信息" width="768" height="300" rowDbClick="doClick">
<odin:gridDataModel >
	  <odin:gridDataCol name="eaz024" />
	  <odin:gridDataCol name="aaz107" />
	  <odin:gridDataCol name="aae030" />
	  <odin:gridDataCol name="aae031" />
	  <odin:gridDataCol name="akb094" />
	  <odin:gridDataCol name="aae013" type="float" isLast="true"/> 
</odin:gridDataModel>
<odin:gridColumnModel>
	<odin:gridRowNumColumn />
	  <odin:gridColumn  hidden="true" dataIndex="aaz107" />
	  <odin:gridColumn  header="医疗机构名称" dataIndex="aae044" width="100"/>
	  <odin:gridColumn  header="结算开始日期" dataIndex="aae030" width="80"/>
	  <odin:gridColumn  header="结算结束日期"  dataIndex="aae031" width="80"/>
	  <odin:gridColumn  header="应付总额"  dataIndex="akb094" width="80"/>
	  <odin:gridColumn  header="备注"  dataIndex="aae013" width="80" />	
	  <odin:gridColumn header="详细" width="100" dataIndex="eaz024"
					 renderer="opsenToDetail" isLast="true"/>	 
</odin:gridColumnModel>
<odin:gridJsonData>
        {data:[]
			    }
</odin:gridJsonData>		
</odin:grid> 
</td>
</tr>
</table>
</odin:base>

</body>
</html>

