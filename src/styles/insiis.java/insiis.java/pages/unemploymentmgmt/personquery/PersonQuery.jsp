<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>失业新查询</title>
<odin:head/>
<script type="text/javascript" src="PersonQuery1.js"></script>
<script type="text/javascript" src="personQueryStub.js"></script>
<script type="text/javascript" src="retriveAac001Stub.js"></script>
<script type="text/javascript" src="CountQueryStub.js"></script>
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
 			<odin:select   property="ajc093" codeType="ajc093" label="失业原因"  filter="aaa102 in ('01','02')"/>
 		    <odin:select property="eab036" label="所属镇/街道" codeType="EAB036" />   
 			<odin:select property="aac004" label="性别" codeType="AAC004" /> 
 			  		     
      </tr>
	  <tr>
            <odin:select   property="aac011"   label="文化程度" codeType="AAC011"  />
 			<odin:select   property="aac005" label="民族"   codeType="AAC005"  value="01"   />	
 			<odin:select   property="aac033"  label="政治面貌"  codeType="AAC033" />  		     
      </tr>
      <tr>
            <odin:textEdit   property="aab004"   label="用工单位"  />
 			<odin:dateEdit property="aac006" label="出生日期"  onchange="ajc090Date(this)"/> 
 		    <odin:dateEdit property="aac006_1" label="至"  onchange="ajc090Date(this)"/> 
      </tr>
      <tr>
            <odin:textEdit   property="num"   label="享受期限"  />
         	<odin:dateEdit property="ajc090" label="登记日期" onchange="ajc090Date(this)"/>
            <odin:dateEdit property="ajc090_1" label="至"  onchange="ajc090Date(this)"/>  	     
      </tr>
      <tr>
 			<odin:select   property="ejc004"  codeType="EJC004" label="人员类型"  />	 	     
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



<odin:toolBar property="myToolBar1">
			<odin:separator />
				<odin:fill></odin:fill>  
			<odin:separator />
				<odin:buttonForToolBar text="导出EXCEL" handler="expExcelData1" isLast="true"></odin:buttonForToolBar> 
</odin:toolBar>	


<odin:editgrid property="gridItem"  sm="row"    topBarId="myToolBar1"         title="查询结果" autoFill="false" width="790" height="430">
<odin:gridDataModel>
 <odin:gridDataCol name="ejc001" />
   <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="aac004" />
  <odin:gridDataCol name="aae135" />
  <odin:gridDataCol name="aac006" />
  <odin:gridDataCol name="aab004" />
  <odin:gridDataCol name="ejc006" />
  <odin:gridDataCol name="ajc092" />
  <odin:gridDataCol name="ajc093" />
  <odin:gridDataCol name="ejc004" />
  <odin:gridDataCol name="ajc097" />
  <odin:gridDataCol name="ajc059" />
  <odin:gridDataCol name="hjlq" />  
  <odin:gridDataCol name="hz" />
  <odin:gridDataCol name="eae007" />       
  <odin:gridDataCol name="eae008" />       
  <odin:gridDataCol name="aac011" />
  <odin:gridDataCol name="aac005" />   
  <odin:gridDataCol name="aac033" />   
  <odin:gridDataCol name="aae005" />   
  <odin:gridDataCol name="aae006" />   
  <odin:gridDataCol name="eab036" />
  <odin:gridDataCol name="aae013"  isLast="true"/>    
</odin:gridDataModel>
<odin:gridColumnModel>

<odin:gridRowNumColumn/>
  <odin:gridColumn  header="失业证号" dataIndex="ejc001" width="100" editor="text"  edited="true"  />
  <odin:gridColumn  header="姓名" dataIndex="aac003" width="100" editor="text" edited="true"  />
  <odin:gridColumn  header="身份证" dataIndex="aae135" width="100" editor="text"   edited="true" />
  <odin:gridColumn  header="性别" dataIndex="aac004" width="100"  edited="false" codeType="AAC004" editor="select"/>
  <odin:gridColumn  header="用工单位" dataIndex="aab004" width="100" editor="text"  edited="true" />
  <odin:gridColumn  header="领取起始时间" dataIndex="eae007" width="100"  edited="false" editor="number" />
  <odin:gridColumn  header="领取终止时间" dataIndex="eae008" edited="false"  width="100" editor="number"/>
   <odin:gridColumn  header="出生年月" dataIndex="aac006" width="100"  edited="false" />
  <!-- <odin:gridColumn  header="缴费开始时间" dataIndex="a1" width="100" />  -->	
  <!--  <odin:gridColumn  header="本次缴费开始时间" dataIndex="a2" width="100"/>  -->	
  <!-- <odin:gridColumn  header="缴费终止时间" dataIndex="a3" width="100"/>  -->	
  <odin:gridColumn  header="农民缴费月数" dataIndex="ejc006" width="100" editor="number"/>
  <odin:gridColumn  header="城镇缴费月数" dataIndex="ajc092" width="100"  editor="number"/>
  <!--   <odin:gridColumn  header="增加原因" dataIndex="a4" width="100" />  -->	
  <odin:gridColumn  header="失业原因" dataIndex="ajc093" width="100" edited="false" codeType="AJC093" editor="select"/>  
  <odin:gridColumn  header="户口性质" dataIndex="ejc004" width="100" edited="false" codeType="AAC009" editor="select"/> 
  <odin:gridColumn  header="本次享受月数" dataIndex="ajc097" width="100" editor="number"/>
  <odin:gridColumn  header="上次剩余月数" dataIndex="ajc059" width="100" editor="number"/>
  <odin:gridColumn  header="合计领取月数" dataIndex="hjlq" width="100" editor="number"/>
  <odin:gridColumn  header="每月领取金额" dataIndex="hz" width="100" editor="number"/> 
  <!--  <odin:gridColumn  header="发放银行" dataIndex="a5"   edited="true" editor="text"  width="100"/>  -->	
  <!--   <odin:gridColumn  header="银行账号" dataIndex="a6" width="100" editor="text"  edited="true"/>  -->
  <odin:gridColumn  header="文化程度" dataIndex="aac011" width="100"  edited="true" codeType="AAC011" editor="select"/>
  <odin:gridColumn  header="民族" dataIndex="aac005" width="100" edited="true" codeType="AAC005" editor="select"/>
  <odin:gridColumn  header="政治面貌" dataIndex="aac033" width="100" edited="true" codeType="AAC033" editor="select"/>
  <odin:gridColumn  header="联系电话" dataIndex="aae005" width="100" edited="true" editor="text" />  
  <odin:gridColumn  header="家庭住址" dataIndex="aae006" width="100" editor="text"  edited="true" />
  <odin:gridColumn  header="户籍所在区" dataIndex="eab036" width="100" edited="true" codeType="EAB036" editor="select"/> 
   <odin:gridColumn  header="备注" dataIndex="aae013" width="100"  isLast="true"editor="text"   edited="true" /> 
</odin:gridColumnModel> 
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
<script>
	Ext.onReady(function(){
	
		document.all.ajc090_1.value=SysParam.sysdate.format('Y-m-d'); //默认设置页面	
		
	
	});	
</script>
</odin:base>
</body>
</html>
<tags:SysParam />
<tags:SysCalControl/>

