<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>职工信息查询</title>
<odin:head/>
<script type="text/javascript" src="WorkQuey.js"></script>
<script type="text/javascript" src="CountQueryStub.js"></script>
<script type="text/javascript" src="personQueryStub.js"></script>
<script type="text/javascript" src="retriveAac001Stub.js"></script>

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
		 
       <tr>
     	
 		 <td> <odin:textEdit   colspan="2"   property="aab003"   label="组织机构代码"  /></td>
 		 <td> <odin:textEdit   colspan="2"   property="aab030"   label="企业地税编码" value='33040000' /></td>
 		  <td> <odin:textEdit   colspan="2"   property="aab001"   label="单位编码"  /></td>	 	     
      </tr>
	  <tr>	
		<td>    <odin:select    property="aab020"   label="单位性质"  codeType="AAB020"/>  	</td>
        <td>	<odin:select   property="aab021"   label="隶属关系"  codeType="AAB021"/>  	</td>
          <td colspan="2"  ><odin:radio property="workplace1"  value="1" label="在职"  /></td>
        
	     
      </tr>
      <tr>
       	   
        	<td><odin:select   property="aac004"   label="性别"  codeType="aac004"/>  	</td>
        	<td><odin:select   property="eab009"   label="所属辖区"   codeType="EAB009"/> </td>
        	 <td colspan="2">   <odin:radio property="workplace1" value="2" label="注销"   /></td>

  	 	   
      </tr>
      <tr>
          <td> <odin:select   property="aab019"   label="单位类型"  codeType="aab019"/>  	</td>
          <td> <odin:select   property="aac009"   label="户口性质"  codeType="aac009"/>   </td>
                  	 <td colspan="2"><odin:radio property="workplace1" value="3" label="全部"  /></td>
          
       </tr>
       <tr>
          <td> <odin:dateEdit   property="cbsj"   label="参保时间"  />  	</td>
          <td> <odin:dateEdit   property="cbsj_1"   label="至"  />   </td>
       </tr>
       <tr>
          <td> <odin:dateEdit   property="tbsj"   label="停保时间"  />  	</td>
          <td> <odin:dateEdit   property="tbsj_1"   label="至" />   </td>     
       </tr> 
	</table>
</odin:groupBox>

<odin:groupBox title="统计">
 	<table>
 		<tr>
 		<td>
 		
 		</td>
		 <td colspan="2"><table><tr>
			<odin:textEdit property="allperson" label="总人数" readonly="true" width="100"/>
			<odin:textEdit property="townperson" label="城镇人数" readonly="true" width="100"/>
			<odin:textEdit property="countryperson" label="农村人数" readonly="true" width="100"/>
			<odin:textEdit property="otherperson" label="其他人数" readonly="true" width="100"/>
		</tr></table></td>	 
		</tr>
	</table>
</odin:groupBox>

<table>
<odin:gridSelectColJs name="aac009" codeType="AAC009"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aac004" codeType="AAC004"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ajc093" codeType="AJC093"></odin:gridSelectColJs>
<odin:gridSelectColJs name="aae160" codeType="AAE160"></odin:gridSelectColJs>
<odin:editgrid property="gridItem"  title="查询结果" autoFill="false" width="790" height="430">
<odin:gridDataModel>
	 <odin:gridDataCol name="aab004"  />
	 <odin:gridDataCol name="aac003"  />
	 <odin:gridDataCol name="aae135"  />
	 <odin:gridDataCol name="aac009"  />
	 <odin:gridDataCol name="aae030"  /> 													
	 <odin:gridDataCol name="aae031"  />
	 <odin:gridDataCol name="aae160"  />
	 <odin:gridDataCol name="aac004"  />
	 <odin:gridDataCol name="aac006"  />
	 <odin:gridDataCol name="aab001"  />  
	 <odin:gridDataCol name="aae013"  isLast="true"/>    
</odin:gridDataModel>
<odin:gridColumnModel>

<odin:gridRowNumColumn/>
 	<odin:gridColumn  header="单位名称" dataIndex="aab004" width="100" edited="true" />
 	<odin:gridColumn  header="姓名" dataIndex="aac003" width="100"  edited="true"  />
 	<odin:gridColumn  header="身份证" dataIndex="aae135" width="100"  edited="true" />
 	<odin:gridColumn  header="户口性质" dataIndex="aac009" width="100" edited="true" codeType="AAC009" editor="select"/>
    <odin:gridColumn  header="缴费起始时间" dataIndex="aae030" width="100" />
 	<odin:gridColumn  header="缴费终止时间" dataIndex="aae031" width="100"/>
 	<odin:gridColumn  header="减少原因" dataIndex="aae160" width="100" editor="select" codeType="AAE160" />
    <odin:gridColumn  header="性别" dataIndex="aac004"  width="100"  edited="true" codeType="AAC004" editor="select"/>
 	<odin:gridColumn  header="出生年月" dataIndex="aac006" width="100"  edited="true" />
 	<odin:gridColumn  header="单位编码" dataIndex="aab001" width="100" edited="true" />
    <odin:gridColumn  header="备注" dataIndex="aae013" width="100"  isLast="true" edited="true" /> 
</odin:gridColumnModel> 
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
</table>
<script>
	Ext.onReady(function(){
	
		 document.all.workplace1[0].checked=true;
		
	
	});	
</script>
</odin:base>
</body>
</html>
<tags:SysCalControl/>

