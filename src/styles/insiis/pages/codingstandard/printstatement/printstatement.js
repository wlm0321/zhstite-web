/*function query(){

if(document.all.ake010_1.value==""){
	 alert("start");
	  	       return false;   
}
if(document.all.ake010_2.value==""){
	 alert("last");
	  	       return false;   
}
if(document.all.aac001.value==""){
	 alert("bianma");
	  	       return false;   
}

var starttime=document.all.ake010_1.value;
var lasttime=document.all.ake010_2.value;
var aac001=document.all.aac001.value;
alert(starttime);
alert(lasttime);
alert(aac001);
 	var sql="select * from ac01 a,kc25 b,kc29 c where a.aac001=b.aac001 and b.aaz217=c.aaz217"+
			"and a.aac001="+aac001+ "and b.ake010>="+starttime+"and b.ake010<="+lasttime+";"
	var params = {};
    params.querySQL = sql;
    params.sqlType = "SQL";
    odin.loadPageGridWithQueryParams('list', params);
}*/





function checkRetrieAdminAudit(response){
	var aac001=response.aac001;
	document.all.aac001.value = aac001;
	var a=document.all.aac001.value;
}





function query1(){
	/*if(document.all.aac001.value==""){
	 alert("请先输入人员信息！");
	  	       return false;   
}*/
   if(document.all.ake010_1.value==""){
	 alert("请输入开始时间！");
	  	       return false;   
}
if(document.all.ake010_2.value==""){
	 alert("请输入结束时间！");
	  	       return false;   
}

var starttime=document.all.ake010_1.value;
var a=starttime.substring(0,4);
var b=starttime.substring(5,7);
var c=starttime.substring(8,10);
var start=a+b+c;

var lasttime=document.all.ake010_2.value;
var a1=lasttime.substring(0,4);
var b1=lasttime.substring(5,7);
var c1=lasttime.substring(8,10);
var last=a1+b1+c1;
var aac001=document.all.aac001.value;
//var eac001=document.all.eac001.value;

   var sql1="select distinct '打印:print1' aaa, a.aac003 aac003, f_getaa10('AAC004',a.aac004) aac004, f_getaa10('AAA029',a.aaa029) aaa029,a.aae135 aae135,c.aaz216 aaz216,f_getaa10('AKA130',b.aka130) aka130,b.akc194 akc194,b.ake010 ake010,b.akc264 akc264,b.elc007 elc007"+
			" from ac01 a,kc25 b,gb09 c"+
             " where a.aac001=b.aac001 and b.aaz216=c.aaz216 and b.ake010 between " + start +" and "+ last;
           if(aac001 != '' && aac001 != null){
           
             sql1=sql1+" and a.aac001= "+aac001;
            
             }
             

  /* var sql1="SELECT gai001,gai002,gai003,gai004,gai005,gai006,gai007,gai008,gai009,gai010,gai011,gai012,gai013,gai014,gai015,gai016,gai017"+ 
             " FROM gb09 a"+
             " where a.gai005="+aac001;*/
             //odin.alert(sql1);
   odin.loadPageGridWithQueryParams("grid",{querySQL:sql1,sqlType:"SQL"});
}

function changeToUrl(value, params, record,rowIndex,colIndex,ds){
	   //document.all.rowIndex.value=rowIndex;
	   //document.all.colIndex.value=colIndex;
	   if(value!=""&&value!=null){
	      if(value.indexOf("|")>-1){
	          var arrUrl = value.split("|");
	          var strUrl ="";
	          for(var i = 0; i < arrUrl.length; i++){
	          	   
	               if(arrUrl[i].indexOf(":")>-1){
	                    var arrEvent = arrUrl[i].split(":"); 
	                    var a=arrEvent[1];     
	                    if(i==0){                       
	                       strUrl ="<a href='javascript:void(0)' onclick='"+arrEvent[1]+"();'>"+arrEvent[0]+"</a>";
	                    }else{
	                       strUrl = strUrl +"/"+ "<a href='javascript:void(0)' onclick='"+arrEvent[1]+"();'>"+arrEvent[0]+"</a>";
	                    }   
	               }
	          } 
	          return strUrl;
	      }else{
	      	 if(value.indexOf(":")>-1){
		      	  var arrEvent = value.split(":");
		          return "<a href='javascript:void(0)' onclick='"+arrEvent[1]+"();'>"+arrEvent[0]+"</a>";
	      	 }
	      }
	   }   
}

function print1(){
	var grid=Ext.getCmp("grid");
	var cell=grid.getSelectionModel().getSelectedCell();
	var record=grid.store.getAt(cell[0]);
	var aaz216=record.get("aaz216");
	odin.billPrint("JX03030038",""," aaz216 "+aaz216,true);
	odin.billPrint("JX03030036",""," aaz216 "+aaz216,true);
	odin.billPrint("JX03030037",""," aaz216 "+aaz216,true);
	
}


 //f.aac001 = ':[aac001]' and e.ake010 between ':[start1]' and  ':[last1]'
//<odin:gridColumn  header=""  dataIndex=""   editor="checkbox" width="40" edited="true"  />
//<odin:gridDataCol name="check"/>
//<td align="right" colspan="1"><odin:button text="打印" handler ="printaa" /></td>
function printaa(){
	if(document.all.aac001.value==""){
	 alert("请先输入人员信息！");
	  	       return false;   
	}
	if(document.all.ake010_1.value==""){
	 	alert("请输入开始时间！");
	  	       return false;   
	}
	if(document.all.ake010_2.value==""){
	 	alert("请输入结束时间！");
	  	       return false;   
	}
	var starttime=document.all.ake010_1.value;
	var a=starttime.substring(0,4);
	var b=starttime.substring(5,7);
	var c=starttime.substring(8,10);
	var start1=a+b+c;
	alert("aaaaaaaaa");
	alert(start1);
	var lasttime=document.all.ake010_2.value;
	var a1=lasttime.substring(0,4);
	var b1=lasttime.substring(5,7);
	var c1=lasttime.substring(8,10);
	var last1=a1+b1+c1;
	alert("aaaaaaaaa");
	alert(last1);
	var aac001=document.all.aac001.value;
	alert(aac001);
	odin.billPrint("JX03030035",""," aac001 "+aac001+" start1 "+start1+" last1 "+last1,true);
	
}

function saveSucc(){
	alert("打印成功!");
	odin.reset();
}
function saveFail(){
	alert("打印失败!");
}

function printaaa(){
	var starttime=document.all.ake010_1.value;
	var lasttime=document.all.ake010_2.value;
	var eac001=document.all.eac001.value;
	printa(eac001,getInfoSucc,null);
	getInfoSucc();
	
}

 
function getInfoSucc(){
	alert("success");
   	window.showModalDialog(contextPath+"/pages/codingstandard/printstatement/pdfv.jsp",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	
	alert("aaaaaaaaaaaaa");
}


 

function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz286.value=rs.aaz107;
		odin.setSelectValue('aae044',rs.aae044);
		document.all.akb0201.value=rs.akb020;	
	}	
}

function save(){
	 odin.submit(document.all.saveprintstatementform,doSuccess,null);  
}
function doSuccess(){
	alert("success");
}

 /*function printPdf(){

              pdfId.LoadFile('D:\\Users\\ex-huangming003\\Desktop\\bcxy2.pdf');

              pdfId.setPageMode("none");

              pdfId.setLayoutMode("DontCare");

              pdfId.printAllFit(false);

       }*/
       
       //odin.reportPrint("JX01030001","Q001","aaz001 "+" aab001 "+" aab004 "+" aae001 "+" ym " + " aae140 ");
	//window.print()
	//window.open("F:/111.pdf");
	//$("#printIframe")[0].contentWindow.print();
	
	//bdhtml = window.document.body.innerHTML;
       // sprnstr = "<!--startprint-->";
       // eprnstr = "<!--endprint-->";
       // prnhtml = bdhtml.substr(bdhtml.indexOf(sprnstr) + 17);
       // prnhtml = prnhtml.substring(0, prnhtml.indexOf(eprnstr));
       // window.document.body.innerhtml = prnhtml;
       // window.print();
       
    //openpdfvAction.do window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	  


