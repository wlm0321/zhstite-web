<%@ page language="java" contentType="text/html; charset=GBK"   pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%@ page import="com.lbs.leaf.cp.util.SysUtil" %>
<%   String ctxpath = request.getContextPath();  %>
<script type="text/javascript" src="UnemploymentSearch.js"></script>
<script type="text/javascript" src="retrivePersonStub.js"></script>
<script type="text/javascript" src="dochangesStub.js"></script>
<script type="text/javascript" src="payBalanceStub.js"></script>
<script type="text/javascript" src="rollbackStub.js"></script>
<script type="text/javascript" src="searchStreetStub.js"></script>
<script type="text/javascript">
	var aae011='<%=SysUtil.getCacheCurrentUser().getUser().getUsername()%>';
</script>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>失业金批量申领登记</title> 
<odin:head/>
<odin:MDParam></odin:MDParam>
</head>
<body>
<odin:base>
<odin:floatDiv property="floatToolDiv"></odin:floatDiv>
<odin:toolBar property="floatToolBar" applyTo="floatToolDiv">
	<odin:textForToolBar text=""/>
	<odin:fill/>
		<odin:buttonForToolBar  text="生成名册"  handler="doCounts"/> 
		<odin:buttonForToolBar  text="记帐"  handler="doCount"/> 
		<odin:buttonForToolBar  text="记帐回退"  handler="doback"/> 
		<odin:buttonForToolBar  text="查询(<U>Q</U>)"  handler="retrivePersonInfo" iconCls="iconToolBarBtnQuery"/>
 		<odin:buttonForToolBar text="打印" handler="save(<U>S</U>)" handler="print" iconCls="iconToolBarBtnSave" isLast="true"></odin:buttonForToolBar> 				


</odin:toolBar>
<br><table><tr><td height="8"></td></tr></table>
<tags:SysParam/>


<tr>
  <td>
	  <odin:groupBox title="查询条件" >
	  <table align="center">  
	   <odin:tabLayOut/> 
              	<tr>
					<odin:select property="zzz999" label="查询类别" codeType="ZZZ999"  required="true"  colspan="2" size="17" onchange="changzzz999"/>
					<odin:dateEdit property="eae008" format="Y-m" label="领取年月" onchange="doChangeDate(this)"  required="true"  size="17"/>
					<odin:select property="eab036" label="所属镇/街道" codeType="EAB036" colspan="4" size="34" />
				</tr>	
	   </table>
	   </odin:groupBox>
	</td>
</tr>




<odin:groupBox title="查询结果" >
<table border="0" id="myform" align="center" width="96%"  cellpadding="0" cellspacing="0">
	<tr>
	  
	   <odin:textEdit property="count" label="总金额"  size="20" readonly="true"  colspan="2" />
	   <odin:textEdit property="unemployment" label="失业金"  size="20" readonly="true"  colspan="2"/>
<!--	   <odin:textEdit property="medicalmgmt" label="医疗补贴"  size="20" readonly="true"  colspan="2"/>	-->
	   <odin:textEdit property="bankcount" label="银行发"  size="20" readonly="true"  colspan="2"/>
	</tr>
	<tr>
<!--	   <odin:textEdit property="dangtong" label="单统"  size="20" readonly="true"   colspan="2"/>-->
		<odin:textEdit property="tongzhang1" label="统帐一"  size="20" readonly="true"   colspan="2"/>
	    <odin:textEdit property="num" label="总人数"  size="20" readonly="true"   colspan="2"/>
	</tr>
</table>













</odin:groupBox>
<table>
<tr>
<td colspan="6">
<odin:gridSelectColJs name="ejc004" codeType="EJC004"></odin:gridSelectColJs>
<odin:gridSelectColJs name="ejc016" codeType="EJC016"></odin:gridSelectColJs>
<odin:gridSelectColJs name="eab036" codeType="EAB036"></odin:gridSelectColJs>
<odin:editgrid property="gridItem"   title="待遇信息" width="770" autoFill="false" height="430">
<odin:gridDataModel>
<odin:gridDataCol name="hz" />
  <odin:gridDataCol name="aac001" />
  <odin:gridDataCol name="eac001" />
  <odin:gridDataCol name="aac003" />
  <odin:gridDataCol name="aae135" />
  <odin:gridDataCol name="aac004" />
  <odin:gridDataCol name="ejc004" />
  <odin:gridDataCol name="ejc001" />
  <odin:gridDataCol name="eae007" />
  <odin:gridDataCol name="eae008" />
  <odin:gridDataCol name="ajc151" />
  <odin:gridDataCol name="ajc076" />
<!--  <odin:gridDataCol name="dantong" />-->
<odin:gridDataCol name="tongzhang1" />
  <odin:gridDataCol name="ejc016" isLast="true"/>
</odin:gridDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn width="30"/>
  <odin:gridColumn  header="汇总"  dataIndex="hz" width="50" hidden="true"/>
  <odin:gridColumn  header="" dataIndex="aac001" hidden="true"/>
  <odin:gridColumn  header="失业证号" dataIndex="ejc001" width="80"/>
  <odin:gridColumn  header="姓名" dataIndex="aac003" width="50"/>
  <odin:gridColumn  header="身份证" dataIndex="aae135" width="140"/>
  <odin:gridColumn  header="失业类型" dataIndex="ejc004" codeType="EJC004" edited="false" editor="select" width="70"/>
  <odin:gridColumn  header="社保编码" dataIndex="eac001" edited="false" width="80"  hidden="true"/>
  <odin:gridColumn  header="性别" dataIndex="aac004" hidden="true"/>
  <odin:gridColumn  header="开始年月" dataIndex="eae007" width="60"/>
  <odin:gridColumn  header="结束年月" dataIndex="eae008" width="60"/>
  <odin:gridColumn  header="失业金" dataIndex="ajc151" width="50" editor="number" edited="false" />
<!--  <odin:gridColumn  header="医疗补贴" dataIndex="ajc076" width="70" editor="number" edited="false" />-->
<!--  <odin:gridColumn  header="单统" dataIndex="dantong" width="70" editor="number" edited="false" />-->
  <odin:gridColumn  header="统帐一" dataIndex="tongzhang1" width="70" editor="number" edited="false" />
  <odin:gridColumn  header="发放状态" dataIndex="ejc016"  editor ="select" codeType="EJC016" width="80" edited="false" isLast="true"/>
</odin:gridColumnModel> 
<odin:gridJsonData>
	{
        data:[]
    }
</odin:gridJsonData>		
</odin:editgrid> 
  
</td>
</tr>
</table>
<script>
	Ext.onReady(				
					function(){	
						var aae011='<%=SysUtil.getCacheCurrentUser().getUser().getUsername()%>';				
						searchStreet(aae011,searchSuccess,doFail);
					}			       
	);
	 function searchSuccess(response){	
			         	  aa=response.data;         	  
			         	  if(aa!=null && aa!=''){//不为空的为街道用户		         	  		 
								filter="aaa102='"+aa+"'";
								odin.loadDataForSelectStore('eab036','EAB036',null,filter);
								odin.setSelectValue("eab036","");	
								
									flag_1=false;//无法记账回退					
			       			 }		          
					}
</script>

</odin:base>
</body>
</html>

