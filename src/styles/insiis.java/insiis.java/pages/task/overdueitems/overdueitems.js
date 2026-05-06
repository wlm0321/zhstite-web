function clear(){}
	
function query(){}
function compute(){}
function save(){}



function succfun(response){

  if(response.data!=0){
     alert("办结成功"+response.data+"次");
     
  }else{
     alert('未查到办结数据！');
  }
 
}



function conclude(){

  odin.submit(document.all.OverdueItemsForm,succfun,null);
}







