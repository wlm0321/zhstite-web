<%@ page language="java" contentType="text/html; charset=GBK"
    pageEncoding="GBK"%>
<%@ taglib uri="/WEB-INF/odin.tld" prefix="odin"%>
<%@ taglib prefix="tags" tagdir="/WEB-INF/tags" %>
<%
	String ctxpath = request.getContextPath();
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=GBK">
<title>Insert title here</title>
<odin:head/>
</head>
<body>
<odin:base>
<script>
		      function doSave()
			  {
			      alert('按钮单击事件触发！');     
			  }
</script>
<table width="100%" >
   <tr>
	 <td margin="0" valign="top"  width="100%">
		<odin:groupBox title="检索信息">
			<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
			     <odin:textEdit property="a1" label="&nbsp;&nbsp;对帐年份" size="15"/>
				 <odin:select property="a2" label="险种" size="15"  data="['01','企业养老保险'],['02','机关事业养老保险'],['04','工伤保险']" required="true"/>
				 <td width="50%">
					 <table>
					    <tr>
					    	<odin:textIconEdit property="a3" label="社保编码" size="15"/>
				            <odin:textEdit property="a4" label="" size="25" disabled="true" />
					    </tr>
					 </table>
				 </td>
			   </tr>
			</table>
			<table border="0" id="myform" align="center" width="100%"  cellpadding="0" cellspacing="0">
			   <tr>
				 <td>
					 <table>
					    <tr>
					    	<odin:textIconEdit property="a5" label="单位编号范围" size="15"/>
				            <odin:textEdit property="a6" label="" size="25" disabled="true" />
				            <td nowrap>&nbsp;&nbsp;→</td>
					    	<odin:textIconEdit property="a7" label="" size="15"/>
				            <odin:textEdit property="a8" label="" size="25" disabled="true" />
					    </tr>					    
					 </table>
				 </td>             
			   </tr> 			   
		    </table>
		</odin:groupBox>
</table>
<table width="100%" >     
	<tr>
		<td td margin="0" valign="top">
			<div id="div_grid1"></div>
	    </td>
		<td margin="0" valign="top" align="left" width="100%">
            <div id="div_grid2"></div>
        </td>	
				
	</tr>	
</table> 
  
<odin:gridWithCheckBox property="grid1" title="单位信息" applyTo="div_grid1" width="160" height="380">
			<odin:gridDataModel>
			  <!--odin:gridDataCol name="checkflag" />   -->  
			  <odin:gridDataCol name="eac012" />
			  <odin:gridDataCol name="aac003" isLast="true" />
			</odin:gridDataModel>
			<odin:gridColumnModel>
			  <odin:gridSmColumn />
			  <!--  odin:gridColumn  id="yes" header="审核" width="20" dataIndex="checkflag" />-->
			  <odin:gridColumn  header="单位编号" width="80" dataIndex="eac012" />
			  <odin:gridColumn  header="单位名称" width="80" dataIndex="aac003" isLast="true"/>
			</odin:gridColumnModel>
			<odin:griddata>
			        ['01002344','浙江工程有限公司'],
			        ['01002345','富春客旅有限公司'],
			        ['01002346','华丰天线厂'],
			        ['01002347','浙江化工有限公司'],
			        ['01000235','市华协金属物资公司'],
			        ['01002362','上海邮政包装用品厂'],
			        ['01002381','浙江凯普斯'],
			        ['01000242','华能活性炭厂'],
			        ['01000244','富力加油站']
			</odin:griddata>		
</odin:gridWithCheckBox>

<odin:window id="window" src="/samples/tag/propertyGridTag.jsp"></odin:window>
<odin:gridWithPagingTool  autoFill="false" rowDbClick="doRDbClick"  url="" property="grid2" pageSize="15" applyTo="div_grid2" title="账户列表" width="603" height="380">
<odin:gridJsonDataModel  id="id" root="data" totalProperty="totalCount">
  <odin:gridDataCol name="a1" />
  <odin:gridDataCol name="a2" />
  <odin:gridDataCol name="a3" />
  <odin:gridDataCol name="a4" />
  <odin:gridDataCol name="a5" />
  <odin:gridDataCol name="a6" />
  <odin:gridDataCol name="a7" />
  <odin:gridDataCol name="a8" />
  <odin:gridDataCol name="a9" />
  <odin:gridDataCol name="a10" />
  <odin:gridDataCol name="a11" />
  <odin:gridDataCol name="a12" />
  <odin:gridDataCol name="a13" />
  <odin:gridDataCol name="a14" />
  <odin:gridDataCol name="a15" />
  <odin:gridDataCol name="a16" />
  <odin:gridDataCol name="a17" />
  <odin:gridDataCol name="a18" />
  <odin:gridDataCol name="a19" />
  <odin:gridDataCol name="a20" />
  <odin:gridDataCol name="a21" />
  <odin:gridDataCol name="a22" />
  <odin:gridDataCol name="a23" />
  <odin:gridDataCol name="a24" />
  <odin:gridDataCol name="a25" />
  <odin:gridDataCol name="a26" />
  <odin:gridDataCol name="a27" />
  <odin:gridDataCol name="a28" />
  <odin:gridDataCol name="a29" />
  <odin:gridDataCol name="a30" />
  <odin:gridDataCol name="a31" />
  <odin:gridDataCol name="a32" />
  <odin:gridDataCol name="a33" />
  <odin:gridDataCol name="a34" />
  <odin:gridDataCol name="a35" />
  <odin:gridDataCol name="a36" />
  <odin:gridDataCol name="a37" />
  <odin:gridDataCol name="a38" />
  <odin:gridDataCol name="a39" />
  <odin:gridDataCol name="a40" />
  <odin:gridDataCol name="a41" />
  <odin:gridDataCol name="a42" />
  <odin:gridDataCol name="a43" />
  <odin:gridDataCol name="a44" /> 
  <odin:gridDataCol name="a45" />
  <odin:gridDataCol name="a46" />
  <odin:gridDataCol name="a47" /> 
  <odin:gridDataCol name="a48" />
  <odin:gridDataCol name="a49" />
  <odin:gridDataCol name="a50" />   
  
  <odin:gridDataCol name="a51" isLast="true"/>
</odin:gridJsonDataModel>
<odin:gridColumnModel>
  <odin:gridRowNumColumn />
  <odin:gridColumn id="yes" header="社保编码"  dataIndex="a1" width="120" />
  <odin:gridColumn header="姓名"  dataIndex="a2" width="120" />
  <odin:gridColumn header="单位编码"  dataIndex="a3" width="120" />
  <odin:gridColumn header="截止上年末个人账户单位划拨部分累计本金"  dataIndex="a4" width="120" />
  <odin:gridColumn header="截止上年末个人账户单位划拨部分累计利息"  dataIndex="a5" width="120" />
  <odin:gridColumn header="截止上年末个人账户单位划拨部分累计利息(储蓄)"  dataIndex="a6" width="120" />
  <odin:gridColumn header="截止上年末个人账户个人缴费部分累计本金"  dataIndex="a7" width="120" />
  <odin:gridColumn header="截止上年末个人账户个人缴费部分累计利息"  dataIndex="a8" width="120" />
  <odin:gridColumn header="截止上年末个人账户个人缴费部分累计利息(储蓄)"  dataIndex="a9" width="120" />
  <odin:gridColumn header="截止上年末累计缴费月数"  dataIndex="a10" width="120" />
  <odin:gridColumn header="截止上年末个人账户个人缴费部分累计本息在本年产生的利息"  dataIndex="a11" width="120" />
  <odin:gridColumn header="截止上年末个人账户单位划拨部分累计利息在本年产生的利息"  dataIndex="a12" width="120" />
  <odin:gridColumn header="截止上年末个人账户个人缴费部分累计利息在本年产生的利息(储蓄)"  dataIndex="a13" width="120" />
  <odin:gridColumn header="截止上年末个人账户单位划拨部分累计利息在本年产生的利息(储蓄)"  dataIndex="a14" width="120" />
  <odin:gridColumn header="本年实缴缴费基数"  dataIndex="a15" width="120" />
  <odin:gridColumn header="养老本年缴费月数"  dataIndex="a16" width="120" />
  <odin:gridColumn header="养老本年账户单位缴费划拨部分本金"  dataIndex="a17" width="120" />
  <odin:gridColumn header="本年缴纳单位缴费划拨部分本年利息"  dataIndex="a18" width="120" />
  <odin:gridColumn header="本年缴纳单位缴费划拨部分本年利息(储蓄)"  dataIndex="a19" width="120" />
  <odin:gridColumn header="养老本年账户个人缴费部分本金"  dataIndex="a20" width="120" />
  <odin:gridColumn header="本年缴纳账户个人缴费部分本年利息"  dataIndex="a21" width="120" />
  <odin:gridColumn header="本年缴纳账户个人缴费部分本年利息(储蓄)"  dataIndex="a22" width="120" />
  <odin:gridColumn header="本年补缴历年缴费月数"  dataIndex="a23" width="120" />
  <odin:gridColumn header="本年补缴历年缴费基数和"  dataIndex="a24" width="120" />
  <odin:gridColumn header="本年补缴历年个人账户单位划入部分累计本金"  dataIndex="a25" width="120" />
  <odin:gridColumn header="本年补缴历年个人账户单位划入部分累计本金(储蓄)"  dataIndex="a26" width="120" />
  <odin:gridColumn header="本年补缴历年个人账户单位划入部分累计利息"  dataIndex="a27" width="120" />
  <odin:gridColumn header="本年补缴历年个人账户个人缴费部分累计本金"  dataIndex="a28" width="120" />
  <odin:gridColumn header="本年补缴历年个人账户个人缴费部分累计利息"  dataIndex="a29" width="120" />
  <odin:gridColumn header="本年补缴历年个人账户个人缴费部分累计利息(储蓄)"  dataIndex="a30" width="120" />
  <odin:gridColumn header="本年缴费月数调整"  dataIndex="a31" width="120" />
  <odin:gridColumn header="本年单位划入本金调整额"  dataIndex="a32" width="120" />
  <odin:gridColumn header="本年个人划入本金调整额"  dataIndex="a33" width="120" />
  <odin:gridColumn header="本年单位划入本金调整额本年利息"  dataIndex="a34" width="120" />
  <odin:gridColumn header="本年个人划入本金调整额本年利息"  dataIndex="a35" width="120" />
  <odin:gridColumn header="本年单位划入本金调整额本年利息(储蓄)"  dataIndex="a36" width="120" />
  <odin:gridColumn header="本年个人划入本金调整额本年利息(储蓄)"  dataIndex="a37" width="120" />
  <odin:gridColumn header="本年末累计缴费月数"  dataIndex="a38" width="120" />
  <odin:gridColumn header="本年末单位划入本金累计"  dataIndex="a39" width="120" />
  <odin:gridColumn header="本年末单位划入利息累计"  dataIndex="a40" width="120" />
  <odin:gridColumn header="本年末个人划入本金累计"  dataIndex="a41" width="120" />
  <odin:gridColumn header="本年末个人划入利息累计"  dataIndex="a42" width="120" />
  <odin:gridColumn header="本年末单位划入利息累计(储蓄)"  dataIndex="a43" width="120" />
  <odin:gridColumn header="本年末个人划入利息累计(储蓄)"  dataIndex="a44" width="120" />
  <odin:gridColumn header="记帐利率"  dataIndex="a45" width="120" />
  <odin:gridColumn header="储蓄利率"  dataIndex="a46" width="120" />
  <odin:gridColumn header="本期欠缴"  dataIndex="a47" width="120" />
  <odin:gridColumn header="累计欠缴"  dataIndex="a48" width="120" />
  <odin:gridColumn header="结息截至年月"  dataIndex="a49" width="120" />
  <odin:gridColumn header="账户记息日期"  dataIndex="a50" width="120" />

  <odin:gridColumn header="账户标志" dataIndex="a51" isLast="true"width="120" />
</odin:gridColumnModel>		
</odin:gridWithPagingTool>

<iframe frameborder='0' width='100%' height='25' src='<%=ctxpath%>/pages/accoutmgmt/printbill/PrintBill_button.jsp'></iframe>


</odin:base>
</body>
</html>


