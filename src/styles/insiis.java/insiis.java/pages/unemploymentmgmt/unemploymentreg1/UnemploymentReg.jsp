<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">

<title>失业登记</title>

<odin:head/>
<odin:MDParam></odin:MDParam>
<script type="text/javascript" src="returnejc001Stub.js"></script>
<script type="text/javascript" src="UnemploymentReg.js"></script>
<script type="text/javascript" src="checkCanRegStub.js"></script>
<script type="text/javascript" src="retrieveOweStub.js"></script>
<script type="text/javascript" src="calcTotalMonthsStub.js"></script>
<script type="text/javascript" src="getEjc001Stub.js"></script>
<script type="text/javascript" src="checkIDIsNotExistStub.js"></script>
<script type="text/javascript" src="calcUnemploymentBenefitStub.js"></script>
</head>
<body>
<odin:base>
<br><table><tr><td height="8"></td></tr></table>
<tags:BasicEmpInfo onPersonSelected ="doSelect" />
<odin:form action="/com/insigma/siis/local/module/unemploymentmgmt/unemploymentreg1/SaveAction.do?method=save" method="post">


<tags:ShortcutKey/>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
	<odin:opLogButtonForToolBar/>
	<odin:buttonForToolBar text="计算((<U>C</U>))" handler="compute" iconCls="iconToolBarBtnCompute" />
	<odin:buttonForToolBar isLast="true"  text="保存(<U>S</U>)" handler="save" iconCls="iconToolBarBtnSave"/>
</odin:toolBar>
<odin:hidden property="aac001"/>
<odin:hidden property="aac004" />
<odin:hidden property="aac003" />
<odin:hidden property="aae135" />
<odin:hidden property="aac006" />
<odin:hidden property="retireYM" />
<odin:hidden property="aae145"/>
<odin:hidden property="aae008"/>
<odin:hidden property="eje002" />
<odin:hidden property="aae007" />
<odin:hidden property="ajc059" />
<odin:hidden property="ejc015" />
<odin:hidden property="ajc151" />
<table width="100%"> 
<tr>
  <td>
	  <odin:groupBox title="失业人员登记信息" width="750">
	  <table align="center">  
	   <odin:tabLayOut/> 
        <tr>
        	<tags:BasicCorpInfoSimple  dispWidth="232" />
     
        <odin:textEdit property="ejc001" label="登记编号" readonly="true" /> 
        	
       
        </tr>	   
        <tr>
            <odin:select   property="ejc004" required="true" codeType="ejc004" label="人员类型" onchange="ejc004Change"  value='01'/>
 		 	<odin:dateEdit property="ajc090" label="失业时间" required="true" onchange="ajc090Date(this)"/> 
 			<odin:select   property="ajc093" required="true" codeType="ajc093" label="失业原因" />  		     
        </tr>
        <tr> 
            <odin:textEdit property="aae005"  label="联系电话" required="true"/>
        	<odin:textEdit property="aae006"  label="联系地址"   colspan="4" width="410"/>       	  
        </tr>  
 
        <tr> 
        	<odin:textEdit property="aae013" label="备注" colspan="6" width="655" />
        </tr>            	
	   </table>
	   </odin:groupBox>
	</td>
</tr>	

<tr>
  <td>
	  <odin:groupBox title="新政策信息录入" width="750">
	  <table align="center">  
	   <odin:tabLayOut/> 
    		<tr>
    			<odin:textEdit property="aac180" label="毕业院校"  width="400"  colspan="4"/>
    			<odin:dateEdit property="aac181" label="毕业时间"  format="Ymd"/> 
			
			
			</tr>
			<tr>
 				<odin:select   property="aac183"   label="所学专业" codeType="AAC183"  />
				<odin:select   property="aac014"   label="专业技术职务" codeType="AAC014"  />
				<odin:select   property="aac015"   label="职业资格等级" codeType="AAC015"  />
			</tr>
			<tr>
				<odin:dateEdit property="aac185" label="取得专业资格日期"  format="Ymd"/>
				<odin:dateEdit   property="adc210"   label="登记/注销日期" format="Ymd"  />
				<odin:select   property="adc200"   label="登记类型" codeType="ADC200"  /> 
			</tr>
			<tr>
 
				<odin:select   property="ajc00a"   label="注销/登记原因" codeType="AJC00A"  />
			</tr>

	   </table>
	   </odin:groupBox>
	</td>
</tr>




<tr>
  <td>
	  <odin:groupBox title="失业人员享受信息" width="750">
	  <table align="center">  
	   <odin:tabLayOut/> 
    		<tr>
    			<odin:textEdit property="aaa222" label="标准金额" required="true" width="160" readonly="true"/>
				<odin:numberEdit property="ajc092" label="城镇工缴费月数" required="true" onchange="ajc059Cchange()"/>
				<odin:numberEdit property="ejc006" label="农民工缴费月数" required="true" readonly="true" onchange="ajc059Cchange()"/>
			</tr>
			<tr>	
				<odin:numberEdit property="ajc097" label="享受月数" required="true" readonly="true" />	
				<odin:numberEdit property="eac046" label="领取金额" required="true" readonly="true" />		  
				<odin:textEdit property="aae010" label="银行账号" maxlength="20" required="true"/>
			</tr>

			<tr>
				<odin:textEdit property="ejc017" label="领款地址"  colspan="4" width="430"/>
			</tr>
	   </table>
	   </odin:groupBox>
	</td>
</tr>	
</table>
<odin:gridSelectColJs name="ejc013" codeType="EJC013" ></odin:gridSelectColJs>
<odin:editgrid property="gridItem"  title="缴费纪录" autoFill="true" width="778" height="230" sm="checkbox"  beforeedit="beFore" afteredit="doCount" >
<odin:gridDataModel>
  <odin:gridDataCol name="aaz001" />
  <odin:gridDataCol name="ejc013" />
  <odin:gridDataCol name="aab001" />
  <odin:gridDataCol name="aab004" /> 
  <odin:gridDataCol name="aae041" /> 
  <odin:gridDataCol name="aae042" />
  <odin:gridDataCol name="flag" /> 
  <odin:gridDataCol name="ajc092" /> 
  <odin:gridDataCol name="ejc006" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn/>
  <odin:gridColumn  header="" dataIndex="aaz001" hidden="true" />
  <odin:gridColumn  header="缴费审核" dataIndex="ejc013"  editor="select" codeType="EJC013" width="70" edited="true"  />
  <odin:gridColumn  header="单位编码" dataIndex="aab001"  editor="text" width="70" edited="false"/>
  <odin:gridColumn  header="单位名称" dataIndex="aab004"  editor="text" width="150" edited="false"/>
  <odin:gridColumn  header="开始年月" dataIndex="aae041"  editor="text"  width="60" edited="false"/>
  <odin:gridColumn  header="终止年月" dataIndex="aae042"  editor="text"  width="60"/>
  <odin:gridColumn  header="是否已经做过登记" dataIndex="flag"   editor="text"  width="60"      hidden="true"      />
  <odin:gridColumn  header="城镇工缴费月数" dataIndex="ajc092"   editor="number"  width="80" edited="false"/>
  <odin:gridColumn  header="农民工缴费月数" dataIndex="ejc006" width="80"   editor="number" isLast="true" edited="false"/>
</odin:gridColumnModel>
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid>
</odin:form>

</odin:base>
</body>
<tags:SysCalControl/>


