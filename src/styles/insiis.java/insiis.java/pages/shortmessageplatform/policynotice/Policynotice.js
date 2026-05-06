 function save(){
    var aae013=document.all.aae013.value;
    
    if(aae013==""||aae013==null){
       alert("政策发布要慎重，政策内容不能为空！");
       return false;
    }else if(aae013.length>70){
      
     if (window.confirm("大于七十个汉字将分成两条短息发送！是否想重新编辑")){
        return false;
      }
    
    }
    
    
    document.all.content.value=aae013;
	odin.submit(document.PolicyNoticeForm, saveSuccess, null);
	
   }
   function saveSuccess(){
    alert("发送成功");
  
   }
function clear(){
  odin.reset();
}

///////////////////////查询//////////////////////////
function query(){
}
function compute(){}

function aae013change(){
   var aae013 = document.all.aae013.value;
   if(aae013.length>70){
     alert("提醒：大于七十个汉字将分成两条短息发送！");
     return false;
   }

}

